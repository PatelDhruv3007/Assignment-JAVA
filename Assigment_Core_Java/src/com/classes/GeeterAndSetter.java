package com.classes;

public class GeeterAndSetter {

	private String name;
	private int a;
	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getA() {
		return a;
	}


	public void setA(int a) {
		this.a = a;
	}


	public static void main(String[] args) {
		
		GeeterAndSetter g1 = new GeeterAndSetter();
		
		g1.setName("Dhruv Patel");
		g1.setA(22);
		
		System.out.println("your name is "+ g1.getName());
		System.out.println("your age is "+g1.getA());
		
	}
}
