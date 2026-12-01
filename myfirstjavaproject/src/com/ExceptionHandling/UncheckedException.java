package com.ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {

	//static int x;
	public static void main(String[] args) {
//		UncheckedException obj = new UncheckedException();
//		obj=null;
//		try {
//			obj.x=10;
//			System.out.println(x);
//		}catch(NullPointerException e) {
//			System.out.println(e.getMessage());
//		}
		
		Scanner sc =new Scanner(System.in);
		try {
			System.out.println("Enter a number : ");
			int a=sc.nextInt();
			System.out.println("Enter another number : ");
			int b=sc.nextInt();
			System.out.println("----> " + (a/b));
		} catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		} catch(InputMismatchException e) {
			System.out.println("Input mismatch " + e.getMessage());
		}catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Finally block executed");
		}

	}

}
