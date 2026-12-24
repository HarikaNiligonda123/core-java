package com.jdbcConn.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionEst {
	static Connection con;
	public static Connection getConnection() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		 con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/harikajdbc","root","12345");
	}catch(Exception e){
		System.out.println(e);
	}
	return con;
	}

}
