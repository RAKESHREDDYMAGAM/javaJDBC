package com.pw.ioi;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.MysqlConnectionPoolDataSource;

public class ConnectionPoolApp {

	public static void main(String[] args) {

		MysqlConnectionPoolDataSource dataSource = 
				new MysqlConnectionPoolDataSource();
		dataSource.setUrl("jdbc:mysql://localhost:3306/classwork");
		dataSource.setUser("root");
		dataSource.setPassword("rakesh0128");
		
		try (Connection connection = dataSource.getConnection();
		     Statement stmt = connection.createStatement();
		     ResultSet rst = stmt.executeQuery("select * from student")){
			
			System.out.println("SID\tSNAME\tSAGE");
			while(rst.next()) {
				System.out.println(rst.getInt(1)+"\t"+rst.getString(2)+"\t"+rst.getInt(3));				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}

/////////////////////////////////////////


package com.pw.test;

import java.sql.Connection;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DBConnection {

	public static HikariDataSource ds;

	static {
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl("jdbc:mysql://localhost/classwork");
		config.setUsername("root");
		config.setPassword("rakesh0128");

		config.setMinimumIdle(5); // idle connections kept ready
		config.setMaximumPoolSize(10); // max connections
		config.setConnectionTimeout(30000); // wait for a free conn

		ds = new HikariDataSource(config);
	}

	public static Connection getConnection() throws Exception{
		return ds.getConnection();
	}

}
