package com.classes;

public class Student {
	
	String name ;
	int age ;
	
	void display() {
		System.out.println("Your name is : " +name);
		System.out.println("Your age is : "+age);
	}

	public static void main(String[] args) {
		Student s = new Student();
		s.age=22;
		s.name="Dhruv";
		
		s.display();
	}
}
