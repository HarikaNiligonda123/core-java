package Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReverseDigitsinLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		List<Integer> lst = new ArrayList<>();
		int num=sc.nextInt();
		while(num>0) {
			int rem = num%10;
			lst.add(rem);
			num=num/10;
			
		}
			System.out.println(lst);	
	}

}
   