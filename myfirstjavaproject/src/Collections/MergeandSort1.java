package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeandSort1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> lst1=new ArrayList<>();
		List<Integer> lst2=new ArrayList<>();
		lst1.add(1);
		lst1.add(3);
		lst1.add(5);
		lst2.add(2);
		lst2.add(4);
		lst2.add(6);
		lst1.addAll(lst2);
		Collections.sort(lst1);
		System.out.println(lst1);
		
		
	}

}
