package com.jdbcConn.da;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jdbcConn.model.SetGet;
import com.jdbcConn.utility.ConnectionEst;

public class  JdbcOperations{
	Connection con;
	public void insert(SetGet o) {
		try {
			con=ConnectionEst.getConnection();
				 PreparedStatement st = con.prepareStatement("insert into emp values(?,?,?)");
			 st.setInt(1,o.getEmp_id());
			 st.setString(2,o.getEmp_name());
			 st.setInt(3,o.getMarks());
			
			int n = st.executeUpdate();
			if(n>0) {
				System.out.println("inserted");
			} else {
				System.out.println("something went wrong");
			}
			con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		
	}
	public void select(SetGet o) {
		try {
			con=ConnectionEst.getConnection();
			 PreparedStatement st = con.prepareStatement("select * from emp");
			 ResultSet rs=st.executeQuery();
			 while(rs.next())  {
				 System.out.print(rs.getInt(o.getEmp_id()) +"  " +rs.getString(o.getEmp_name()) +" " + rs.getInt(o.getMarks()));
			 }
			 con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	

}
