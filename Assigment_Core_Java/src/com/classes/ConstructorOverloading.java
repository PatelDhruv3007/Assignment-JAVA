package com.classes;

public class ConstructorOverloading {

	int age;
	String name;
	
	ConstructorOverloading(){
		name="unknown";
		age=22;
	}
	ConstructorOverloading(String n){
		name = n;
		age=22;
	}
	ConstructorOverloading(String n,int a){
		name = n;
		age = a;
	}
	
	void display() {
		System.out.println("your name is "+name+" and the age is "+age);
	}
	
	public static void main(String[] args) {
		
		ConstructorOverloading s1 = new ConstructorOverloading();
		ConstructorOverloading s2 = new ConstructorOverloading("Dhruv");
		ConstructorOverloading s3 = new ConstructorOverloading("Dhruv Patel",22);
		
		s1.display();
		s2.display();
		s3.display();
		
	}
}
