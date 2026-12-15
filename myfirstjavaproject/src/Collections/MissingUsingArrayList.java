package Collections;

import java.util.ArrayList;
import java.util.List;

public class MissingUsingArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> lst = new ArrayList<>();//102  104  106
		List<Integer> mis  = new ArrayList<>();
		lst.add(102);
		lst.add(104);
		lst.add(106);
		for(int i=lst.getFirst();i<=lst.getLast();i++) {
		
			if(!lst.contains(i))  {
				mis.add(i);
			}
			
		}
		System.out.println(mis);
	}

}
