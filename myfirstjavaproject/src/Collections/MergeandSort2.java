package Collections;

import java.util.ArrayList;
import java.util.List;

public class MergeandSort2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> lst1=new ArrayList<>(); // 1 3 5
		List<Integer> lst2=new ArrayList<>();  // 2 4 6
		lst1.add(1);
		lst1.add(3);
		lst1.add(5);
		lst2.add(2);
		lst2.add(4);
		lst2.add(6);
		for(int i=0;i<lst2.size();i++) {
			lst1.add(lst2.get(i));
		}
		System.out.println("before sorting : " + lst1);
		//lst1.addAll(lst2);
		for(int i=0;i<lst1.size();i++) {
			for(int j=0;j<lst1.size()-i-1;j++) {
				if(lst1.get(j)>lst1.get(j+1)) {
					int temp = lst1.get(j); 
					lst1.set(j, lst1.get(j+1));
					lst1.set(j+1, temp);
				}
			}
		}
		System.out.println(lst1);


	}

}
