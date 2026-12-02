package com.ExceptionHandling;

import java.util.Scanner;

public class ArrayIndexException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] arr = {1,2,3,4,5};
		try {
			System.out.println("Enter the index : ");
			int index=sc.nextInt();
//			for(int i=0;i<arr.length;i++) {
//				if(i==index) {
//					System.out.println("The element in that index is : " + arr[i]);
//					break;
//				}
//			}
			System.out.println(arr[index]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}finally {
			System.out.println("finally is called");
		}

	}

}
