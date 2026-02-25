package com.inheritence;


class Sid{
	int id = 101;
	void display() {
		System.out.println("your id is : "+id);
	}
}
class Sname extends Sid {
	String name = "Dhruv";
	void show() {
		System.out.println("Your name is "+name);
	}
}

public class Inheritence {

	public static void main(String[] args) {
		Sname s = new Sname();
		s.show();
		s.display();
	}
}
