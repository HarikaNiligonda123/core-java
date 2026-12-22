package com.jdbcConn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JdbcInsertQuery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/harikajdbc","root","12345");
			Statement st = con.createStatement();
			String sql = "insert into emp values(8,'Sathwika',100)";
			int n =st.executeUpdate(sql);
			if(n>0) {
				System.out.println("inserted");
			} else {
				System.out.println("something went wrong");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
