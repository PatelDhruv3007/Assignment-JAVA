package com.interfaces;

interface Student{
	void name();
}
interface Sid{
	void id();
}

public class MultipleInterfaces implements Student , Sid {

	public void name() {
		System.out.println("my name is dhruv");
	}
	
	public void id() {
		System.out.println("My student id is 103");
	}
	public static void main(String[] args) {
		MultipleInterfaces m = new MultipleInterfaces();
		
		m.name();
		m.id();
				
	}
}
