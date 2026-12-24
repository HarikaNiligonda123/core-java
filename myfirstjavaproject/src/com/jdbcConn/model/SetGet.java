package com.jdbcConn.model;

public class SetGet {
	private int emp_id;
	private String emp_name;
	private  int marks;
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	public String getEmp_name() {
		return emp_name;
	}
	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "SetGet [emp_id=" + emp_id + ", emp_name=" + emp_name + ", marks=" + marks + "]";
	}
	

}
