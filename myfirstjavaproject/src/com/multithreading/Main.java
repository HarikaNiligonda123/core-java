package com.multithreading;
class Student extends Thread {
	int sno;
	String sname;
	int percentage;
	public Student(int sno, String sname, int percentage) {
		this.sno = sno;
		this.sname = sname;
		this.percentage = percentage;
	}
	@Override
	public void run() {
		System.out.println("student no : " + sno);
		System.out.println(" student name : " + sname);
		System.out.println("student percentage : " +percentage);
	}
	
}

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student(1,"Harika",100);
		Student s2=new Student(2,"Mavya",105);
		Student s3=new Student(3,"Saritha",190);
		s1.start();
		s2.start();
		s3.start();
	}

}
