package com.Arrays;

import java.util.Arrays;

public class FirstMaxOccurenece {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {5,7,4,9,2,3};
		///int max = Integer.MIN_VALUE;
		int idx=0;
		int[] res= new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			boolean flag=false;
			//if(i<arr.length-1) {
			if(i==arr.length-1) idx=0;
			else idx=i+1;
			for(int j=idx;j<arr.length;j++) {
				if(arr[j]>arr[i]  && flag==false) {
					res[i]=arr[j];
					///////max=arr[j];
					flag=true;
					break;
				}
			}
			if(!flag) {
				res[i]=-1;
			}
			}
		
//			}else {
//					
//					for(int j=0;j<arr.length;j++) {
//						if(arr[j]>arr[i] && flag==false) {
//							res[i]=arr[j];
//							flag=true;
//							break;
//						}
//					}
//					if(!flag) {
//						res[i]=-1;
//					}
//				}
//			}
		System.out.println(Arrays.toString(res));
	}

}
