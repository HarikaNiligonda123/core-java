package com.jdbcConn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class jdbcConnectExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/harikajdbc","root","12345");
			Statement st = con.createStatement();
			int n=st.executeUpdate("insert into emp values(5,'Saritha',100),(6,'Saritha',105)");
			if(n>0) {
				System.out.println("inserted");
			} else {
				System.out.println("Something went wrong");
			}
			con.close();
			st.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
