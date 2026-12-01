package com.Arrays.Sortings;

import java.util.Arrays;

public class InserttionSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {5,4,3,2,1};
		System.out.println("Before sorting : " + Arrays.toString(arr));
		int temp;
		for(int i=1;i<arr.length;i++) {
			temp=arr[i];
			int j=i;
			while( j>0&&arr[j-1]>temp) {
				arr[j]=arr[j-1];
				j=j-1;
			}
			arr[j]=temp;
		}
		System.out.println("************Insertion sort *************");
		System.out.println("After sorting : "+ Arrays.toString(arr));

	}

}
