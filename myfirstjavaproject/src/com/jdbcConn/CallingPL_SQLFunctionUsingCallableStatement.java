package com.jdbcConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class CallingPL_SQLFunctionUsingCallableStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase","root","12345");
			CallableStatement st = con.prepareCall("{?=call sal_icrease(?)}");
			st.registerOutParameter(1, java.sql.Types.INTEGER);
			st.setInt(2, 1000);
			st.execute();
			int n=st.getInt(1);
			System.out.println("salary : " + n);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
