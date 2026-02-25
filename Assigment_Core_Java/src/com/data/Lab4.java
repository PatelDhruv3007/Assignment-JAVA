package com.data;

public class Lab4 {

	public static void main(String[] args) {
		System.out.println("Implicit type casting");
		int a=10;
		double b =a;
		System.out.println("Origanal value :"+a);
		System.out.println("Value after converted :"+b);
		
		System.out.println("Explicit type casting");
		double c=10.98462;
		int d =(int)c;
		System.out.println("Origanal value :"+c);
		System.out.println("Value after converted :"+d);
	}
}
