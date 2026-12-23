package com.java.Strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class checkAnagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] str = {"eat","tea","tan","ate","nat","bat"};
		boolean strres[] = new boolean[str.length];
		List<List<String>> lst = new ArrayList<>();
		for(int i=0;i<str.length;i++) {
			if( strres[i]==true) continue; 
			List<String> l=new ArrayList<>();
			for(int j=i+1;j<str.length;j++) {
				if(str[i].length()!=str[j].length()) {
					break;
				}else if(str[i].length() ==str[j].length()) {
					char[] ch1=str[i].toCharArray();
					char[]ch2=str[j].toCharArray();
					Arrays.sort(ch1);
					Arrays.sort(ch2);
					if(Arrays.equals(ch1, ch2)) {
						strres[i]=true;
						strres[j]=true;
						if(!l.contains(str[i])) {
							l.add(str[i]);
						}
						if(!l.contains(str[j])) {
							l.add(str[j]);
						}
					}
					
				}
				
			} 
			if(strres[i]==false) l.add(str[i]);
			lst.add(l);
		}
		System.out.println("Anagram : ");
		System.out.println(lst);

	}

}
