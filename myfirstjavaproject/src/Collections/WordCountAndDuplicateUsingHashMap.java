package Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordCountAndDuplicateUsingHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str =sc.nextLine();
		String[] s=str.split(" ");
		Map<String,Integer>  hm= new HashMap<>();
		for(int i=0;i<s.length;i++) {
			hm.put(s[i],hm.getOrDefault(s[i], 0)+1);
		}
		System.out.println(hm);
		for(Map.Entry<String,Integer> entry : hm.entrySet()) {
			if(entry.getValue() > 1) {
				System.out.println(entry.getKey());
			}
		}

	}

}
