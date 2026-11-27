package com.Arrays;

public class MissingNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {0,1,2,4};
		///general method
		for(int i=0;i<arr.length;i++) {
			if(i!=arr[i]) {
				System.out.println("Missing Number is : " + i);
				break;
			}
		}
		///formula method:
		int n=arr.length;
		int sum=(n*(n+1))/2;
		int arr_sum=0;
		for(int i=0;i<arr.length;i++) {
			arr_sum += arr[i];
		}
		System.out.println("Missing Number is : " + (sum-arr_sum));
		///using xor
		int xor=0;
		for(int i=0;i<arr.length;i++)
		{
			xor = xor^arr[i];
		}
		for(int i=0;i<=arr.length;i++) {
			xor = xor^i;
		}
		System.out.println("Missing NUmber is : " + xor);
	}

}
