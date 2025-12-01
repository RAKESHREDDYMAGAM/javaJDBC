package com.pw;

import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestApp {

    public static void main(String[] args) throws IOException {

        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();

        boolean flag = false;

        Student std=null;
        try {
        	Integer sid = 10; // ID to delete

            // Lazy load reference
             std = s.getReference(Student.class, sid);
//             std = s.get(Student.class, sid);
             System.out.println(std.getSname());
             System.out.println(std.getSage());
             System.out.println(std.getSadd());


            

            flag = true;

        } catch (Exception e) {
            flag = false;
            e.printStackTrace();
        }

        if (flag) {
            System.in.read();
            System.out.println(std);
            tx.commit();
            System.out.println("Record deleted successfully");
        } else {
            tx.rollback();
            System.out.println("Record not deleted");
        }

        s.close();
        sf.close();
    }
}

/////////////////////////////////////////////

package com.pw;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Table;

@Entity
@Table(name = "StudentTab")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sid")
    private Integer sid;

    @Column
    private String sname;

    @Column
    private Integer sage;

    @Column
    private String sadd;

    public Student() {
        // REQUIRED by Hiber
    	super();
    }

    public Integer getSid() {
		return sid;
	}

	public String getSname() {
		return sname;
	}

	public Integer getSage() {
		return sage;
	}

	public String getSadd() {
		return sadd;
	}

	public Student(Integer sid, String sname, Integer sage, String sadd) {
    	
    	this.sid=sid;
        this.sname = sname;
        this.sage = sage;
        this.sadd = sadd;
    }

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sage=" + sage + ", sadd=" + sadd + "]";
	}

	
}
