package Collections;

import java.util.Scanner;
import java.util.Stack;

public class ValidParenthesis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Stack<Character> st = new Stack<>();
		System.out.println("Enter input : ");
		String input = sc.next();
		boolean res = true;
		if(input.length()%2!=0) {
			res=false;
		}else {
		for(int i=0;i<input.length();i++) {
			if(input.charAt(i)=='(' || input.charAt(i)=='{' || input.charAt(i)=='[') {
				st.push(input.charAt(i));
			}else {
					if(input.charAt(i)==')' && st.peek()!='(') {
						res=false;
						break;
					} else if(input.charAt(i)=='}' && st.peek()!='{') {
						res=false;
						break;
					}
					else if(input.charAt(i)==']' && st.peek()!='[') {
						res=false;
						break;
					}else {
						st.pop();
					}
				}
		}
			
		}
		if(res==true&& st.isEmpty() ) {
			System.out.println("valid");
		} else {
			System.out.println("INvalid");
		}

	}

}
