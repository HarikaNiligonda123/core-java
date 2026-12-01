package com.Arrays;

import java.util.Arrays;

public class Kthlargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {4,5,7,1,3};//1 3 4 5 7
		//Arrays.sort(arr);
		int k=3;
		//System.out.println("Kth largest element: " + arr[arr.length-k]);
		
		int kthlargest=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>kthlargest) {
				kthlargest=arr[i];
			}
		}
		for(int i=0;i<k-1;i++) {
			int curmax=0;
			for(int j=0;j<arr.length;j++) {
				if(arr[j]>curmax && arr[j] < kthlargest) {
					curmax=arr[j];
					
				}
			}
			
			kthlargest=curmax;
		}
		System.out.println("kth largest : " + kthlargest);
	}

}
