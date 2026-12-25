package com.jdbcConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CallableStatementusingProceduresInPLSQL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase","root","12345");
			CallableStatement cs=con.prepareCall("{call Procedure1(?,?)}");
			cs.setString(1, "Harika");
			cs.registerOutParameter(2, java.sql.Types.VARCHAR);
			cs.execute();
			String n=cs.getString(2);
			System.out.println(n);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
