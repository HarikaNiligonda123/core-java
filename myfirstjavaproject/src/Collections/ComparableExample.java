package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class EmployeeDetails implements Comparable<EmployeeDetails>{
	public int e_id;
	public String e_name;
	public int sal;
	public EmployeeDetails(int e_id, String e_name, int sal) {
		super();
		this.e_id = e_id;
		this.e_name = e_name;
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "EmployeeDetails [e_id=" + e_id + ", e_name=" + e_name + ", sal=" + sal + "]\n";
	}
	@Override
	public int compareTo(EmployeeDetails o) {
		// TODO Auto-generated method stub
		if(this.sal<o.sal) {
			return 1;
		} else if(this.sal>o.sal) {
			return -1;
		}else {
			return 0;
		}
		
	}
	
}
public class ComparableExample {
	public static void main(String[] args) {
	EmployeeDetails o1=new EmployeeDetails(1,"Harika",10000);
	EmployeeDetails o2=new EmployeeDetails(1,"Mavya",20000);
	EmployeeDetails o3=new EmployeeDetails(1,"Saritha",30000);
	EmployeeDetails o4=new EmployeeDetails(1,"Abhitha",40000);
	EmployeeDetails o5=new EmployeeDetails(1,"Sunitha",50000);
	List<EmployeeDetails> lst=new ArrayList<EmployeeDetails>();
	lst.add(o1);
	lst.add(o2);
	lst.add(o3);
	lst.add(o4);
	lst.add(o5);
	Collections.sort(lst);
	System.out.println(lst);
	
	
	}
}
