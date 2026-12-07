package com.ExceptionHandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CheckedExceptions {

	public static void main(String[] args) throws ClassNotFoundException, SQLException{
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase","root","12345");
		System.out.println("connection estalished");
		Statement st = con.createStatement();
		System.out.println("Statement created");
		String sql="select *  from emp";
		ResultSet res=st.executeQuery(sql);
		//ResultSet res2=st.executeUpdate("insert into emp values(99,"ABC","CLERK",7839,"1298-8-9",2000,)
		System.out.println("result set");
		while(res.next()) {
			System.out.print(res.getInt(1)+"       ");
			System.out.print(res.getString(2)+"      ");
			System.out.print(res.getString(3)+"      ");
			System.out.print(res.getInt(4)+"        ");
			System.out.print(res.getString(5)+"       ");
			System.out.print(res.getInt(6)+"       ");
			System.out.print(res.getInt(7)+"        ");
			System.out.print(res.getInt(8)+"        ");
			System.out.println();
		}
		res.close();
		st.close();
		con.close();
	}

}
