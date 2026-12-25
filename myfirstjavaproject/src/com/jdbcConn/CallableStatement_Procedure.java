package com.jdbcConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CallableStatement_Procedure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase","root","12345");
			CallableStatement cs=con.prepareCall("{call salincrement(?,?)}");
			cs.setInt(1, 10000);
			cs.registerOutParameter(2, java.sql.Types.INTEGER);
			cs.execute();
			int n=cs.getInt(2);
			System.out.println(n);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
