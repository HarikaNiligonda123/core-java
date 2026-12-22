package Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapImp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String str =  sc.next();
		Map<Character,Integer> hm= new HashMap<>();
		for(int i=0;i<str.length();i++) {
			hm.put(str.charAt(i), hm.getOrDefault(str.charAt(i), 0)+1);//hm.getOrDefault(str.charAt(i), 0)+1
		}
		System.out.println(hm);

	}

}
