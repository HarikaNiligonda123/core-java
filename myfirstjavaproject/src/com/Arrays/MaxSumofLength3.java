package com.Arrays;

public class MaxSumofLength3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,-1,5,7,9,8};
		int k=3;
		int max=Integer.MIN_VALUE;
		int idx=0;
		for(int i=0;i<arr.length;i++) {
			   int sum=0;
			if(i<=arr.length-k) {
				//sum=0;
			for(int j=i;j<i+k;j++) {
				sum += arr[j];
			}
			max=Math.max(max, sum);
			} else {
				sum= sum-arr[i-1];
				sum=sum+arr[idx++];
				sum=Math.max(max, sum);
				
			}
			}
		
			//} 
		System.out.println("max : " + max);

	}

}
