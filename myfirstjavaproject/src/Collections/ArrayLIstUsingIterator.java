package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayLIstUsingIterator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> lst = new ArrayList<>();
		lst.add(10);
		lst.add(20);
		lst.add(33);
		lst.add(40);
		lst.add(50);
		System.out.println(lst);
		Iterator<Integer> i=lst.iterator();
		int evencount=0;
		int oddcount=0;
		while(i.hasNext()) {
			int x=i.next();
			if(x%2==0) {
				evencount++;
			} else {
				oddcount++;
			}
		}
		  //another  way using for loop
		int e=0;
		int o=0;
		for(int j=0;j<lst.size();j++) {
			if(lst.get(j)%2 == 0) e++;
			else o++;
		}
		System.out.println(evencount);
		System.out.println(oddcount);
		System.out.println(e);
		System.out.println(o);
		}

}
