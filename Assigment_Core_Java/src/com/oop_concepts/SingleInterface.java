package com.oop_concepts;


class Animal{
	void eat() {
		System.out.println("animal is eating");
	}
}

class Barking extends Animal{
	void bark() {
		System.out.println("dog is barking");
	}
}

public class SingleInterface {

	public static void main(String[] args) {
		Barking d = new Barking();
		d.bark ();
		d.eat();
	}
}
