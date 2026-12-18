package Collections;

import java.util.Scanner;
import java.util.Stack;

public class StackUndo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Stack<String> st = new Stack<>();
		System.out.println("Enter no of words : ");
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			String str = sc.next();
			st.push(str);
		}
		st.pop();
		while(!st.isEmpty()) {
			String res=st.pop();
			System.out.print(res +" ");
		}

	}

}
