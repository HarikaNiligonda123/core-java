package com.Arrays.TwoDimensional;

import java.util.Scanner;

public class RangesIncludeinGivenRanges {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[][] ranges=new int[4][2];
		for(int i=0;i<4;i++) {
			for(int j=0;j<2;j++) {
				ranges[i][j]=sc.nextInt();
			}
		}
		
//		1 3
//		2 5
//		1 9
//		5 6
		for(int i=0;i<ranges.length;i++) {
			int s=ranges[i][0];//1
			int e=ranges[i][1];//9
			int c=0;
			for(int j=0;j<ranges.length;j++) {
				int cs=ranges[j][0];//5
				int ce=ranges[j][1];//6
				
				if(i!=j && s>=cs && e<=ce) {
					c++;
					break;
				}
				
			}
			System.out.println(s + " " + e + "--> " + c);
		}
		

	}

}
