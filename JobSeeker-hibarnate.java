package com.pw;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.commons.io.IOUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestApp {

    public static void main(String[] args) throws IOException {

        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Fetch from DB
        JobSeeker js = session.find(JobSeeker.class, 4);

        // Write image to file
        FileOutputStream fos = new FileOutputStream("copied.jpg");
        FileOutputStream fos2 = new FileOutputStream("copiedResume.pdf");
        IOUtils.copy(js..)

        tx.commit();
        session.close();
        sf.close();

        System.out.println("Files extracted successfully!");
    }
}
////////////////////
package com.pw;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table
public class JobSeeker {
	@Id
	Integer jsId;
	@Column
	String jsName;
	@Column
	String jsADD;
	@Column
	Long mob;
	
	@Lob
	byte[] jsImage;
	@Lob
	byte[] jsResume;

	public Integer getJsId() {
		return jsId;
	}
	public void setJsId(Integer jsId) {
		this.jsId = jsId;
	}
	public String getJsName() {
		return jsName;
	}
	public void setJsName(String jsName) {
		this.jsName = jsName;
	}
	public String getJsADD() {
		return jsADD;
	}
	public void setJsADD(String jsADD) {
		this.jsADD = jsADD;
	}
	public Long getMob() {
		return mob;
	}
	public void setMob(Long mob) {
		this.mob = mob;
	}
	public byte[] getJsImage() {
		return jsImage;
	}
	public void setJsImage(byte[] jsImage) {
		this.jsImage = jsImage;
	}
	public byte[] getJsResume() {
		return jsResume;
	}
	public void setJsResume(byte[] jsResume) {
		this.jsResume = jsResume;
	}
	
	

}
