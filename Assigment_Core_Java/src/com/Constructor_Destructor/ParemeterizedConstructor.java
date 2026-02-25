package com.Constructor_Destructor;


public class ParemeterizedConstructor {

	int id;
	String name;
	int age;
	
	public ParemeterizedConstructor(int i,String n,int a) {
		id = i;
		name = n;
		age = a;
	}
	void display() {
		System.out.println("My student id "+id);
		System.out.println("My name is "+name);
		System.out.println("My age is "+age);
	}
	
	
	public static void main(String[] args) {
	
		ParemeterizedConstructor p = new ParemeterizedConstructor(101, "Dhruv Patel", 22);
		p.display();
	}
}
