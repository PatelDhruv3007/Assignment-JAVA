package com.method;

public class Lab2 {

	public int add(int a, int b) {
		return a + b;
	}
	public double add(double a, double b) {
		return a + b;
	}
	public int add(int a, int b , int c) {
		return a + b + c;
	}
	public static void main(String[] args) {
		
		Lab2 l = new Lab2();
		
		System.out.println("sum :"+l.add(10, 20));
		System.out.println("sum of double : "+l.add(29.32, 69.69));
		System.out.println("sum of 3 parameter int : "+l.add(10, 20, 30));
	}
}
