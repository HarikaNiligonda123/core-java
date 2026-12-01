package com.Arrays;

public class MaxSubArraySum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] num= {-2,1,-3,4,-1,2,1,-5,4};
		int res_Sum=Integer.MIN_VALUE;
		int f=-1,s=-1;
		//Carry Forward Technique
		if(num.length==1) {
			res_Sum=num[0];
		}
		for(int i=0;i<num.length;i++) {
			int curSum=0;
			for(int j=i;j<num.length;j++) {
				curSum += num[j];
				if(curSum>res_Sum) {
				res_Sum=Math.max(curSum, res_Sum);
				f=i;
				s=j;
			}
		}
		}
		System.out.println("Maximum Sub Array sum is : " + res_Sum);
		System.out.println("The first index :  "+ f +"  | The second index is : " + s);

	}
	

}
