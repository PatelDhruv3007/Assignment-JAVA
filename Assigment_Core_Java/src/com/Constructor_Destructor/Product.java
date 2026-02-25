package com.Constructor_Destructor;

public class Product {

	int id;
	String name;
	int age;
	
	
	Product(int i) {
		id = i;
		name="dhruv";
		age=22;
	}
	Product(int i , String n) {
		id = i;
		name= n;
		age=22;
	}
	Product(int i , String n, int a) {
		id = i;
		name= n;
		age=a;
	}
	
	void display() {
		System.out.println(id+" "+name+" "+age);
	}
	public static void main(String[] args) {
		
		Product p1 = new Product(101);
		Product p2 = new Product(102,"Dhruv");
		Product p3 = new Product(103,"Dhruv patel",23);
		
		p1.display();
		p2.display();
		p3.display();
	}
}
