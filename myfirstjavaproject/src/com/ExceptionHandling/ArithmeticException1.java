package com.ExceptionHandling;

import java.util.Scanner;

public class ArithmeticException1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try {
		System.out.println("Enter number1: ");
		int  a=sc.nextInt();
		System.out.println("Enter number2: ");
		int b=sc.nextInt();
		System.out.println("The result of (a/b) is : " + (a/b));
			
		} catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}finally {
			System.out.println("final block is called");
		}

	}

}
