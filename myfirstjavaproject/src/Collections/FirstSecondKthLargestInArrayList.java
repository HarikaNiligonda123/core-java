package Collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FirstSecondKthLargestInArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> lst = new ArrayList<>();
		lst.add(10);
		lst.add(2);
		lst.add(3);
		lst.add(40);
		lst.add(5);
		int k=4;
//      lst.sort(Comparator.naturalOrder()); // using inbuilt sort method from ArrayList.........  Ascending order
//      lst.sort(Comparator.reverseOrder());  // ..........................Descending order		
//		System.out.println("First max : " + lst.get(lst.size()-1));    
//		System.out.println("Second max : " + lst.get(lst.size()-2));
//		System.out.println("kth largest : " + lst.get(lst.size()-k));
		int first_max=0;
		int second_max=0;
		for(int i=0;i<lst.size();i++) {
			if(lst.get(i)>first_max) {
				first_max=lst.get(i);
			}
		}
		for(int i=0;i<lst.size();i++) {
			if(lst.get(i)<first_max && lst.get(i)>second_max) {
				second_max=lst.get(i);
			}
		}
		for(int i=0;i<k;i++) {
			int max=0;
			int idx=0;
			for(int j=0;j<lst.size();j++) {
				if(lst.get(j)>max) {
					max=lst.get(j);
					idx=j;
				}
			}
			lst.set(idx, Integer.MIN_VALUE);
			if(i==k-1) {
				System.out.println("kth largest : "+ max);
				break;
			}
		}
		System.out.println("first max : " + first_max);
		System.out.println("Second max : " + second_max);
		
		}

}
