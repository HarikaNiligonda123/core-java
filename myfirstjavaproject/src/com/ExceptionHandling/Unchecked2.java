package com.ExceptionHandling;

import java.util.Scanner;

public class Unchecked2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		try {
		System.out.println("Enter num1 as String : ");
		String s1=sc.next();
		System.out.println("Enter num2 as String : ");
		String s2 = sc.next();
		int num1=Integer.parseInt(s1);
		int num2=Integer.parseInt(s2);
		System.out.println("a/b is : " + (num1/num2));
		
		}catch(NumberFormatException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		} catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("finally is called!!");
		}

	}

}
