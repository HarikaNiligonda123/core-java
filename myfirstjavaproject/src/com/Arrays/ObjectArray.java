package com.Arrays;

public class ObjectArray {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Object[]  arr = {10,20,new Object[] {30,40 ,new Object[] {60,70}},50};
		int sum = 0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i] instanceof Integer) {
				sum  = sum+ (Integer)arr[i];
			} else if(arr[i] instanceof Object) {
				Object[] arr1 = (Object[])arr[i];
				for(int j=0;j<arr1.length;j++ ) {
					sum = sum + (Integer)arr1[j];
				}
			}
		}
		System.out.println(sum);

	}

	
}
