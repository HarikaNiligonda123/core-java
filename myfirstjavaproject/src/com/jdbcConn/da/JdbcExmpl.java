package com.jdbcConn.da;

import com.jdbcConn.model.SetGet;
public class JdbcExmpl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SetGet obj = new SetGet();
		JdbcOperations obj1=new JdbcOperations();
		      
		obj.setEmp_id(101);
		obj.setEmp_name("Aupriya");
		obj.setMarks(1000);
		//obj1.insert(obj);
		obj1.select(obj);
	}

	

}
