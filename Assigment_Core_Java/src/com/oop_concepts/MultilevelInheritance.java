package com.oop_concepts;

class Vehicle{
	void start() {
		System.out.println("vehical started");
	}
}
class Car extends Vehicle{
	 void drive() {
		 System.out.println("Dhruv is driving");
	 }
}
class Carname extends Car {
	void sppeed() {
		System.out.println("top speed is 250km/h of Mustang");
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		Carname c = new Carname();
		c.start();
		c.drive();
		c.sppeed();
	}
}
