package com.method;

public class Lab3 {
	
	static String cname ="TCS";
	int empid;
	String name;
	
	public Lab3(int id, String n) {
		empid = id;
		name = n;
		
	}
	
	static void changecname(String newcname) {
		cname = newcname;
	}
	
	void display() {
		System.out.println(empid+" "+name+" "+cname);
	}
	public static void main(String[] args) {
		
		Lab3 l1 = new Lab3(101, "Dhruv");
		Lab3 l2 = new Lab3(101, "Dhruv");
		
		l1.display();
		l2.display();
		
		Lab3.changecname("infosys");
		l1.display();
		l2.display();
	}
}
