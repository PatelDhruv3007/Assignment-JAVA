package com.Exception;

public class Exception {
 
	public static void main(String[] args) {
		
		int a = 20;
		int b= 30;
		
		try {
			int ans = a/b;
			System.out.println("Result :"+ans);
		} 
		catch (ArithmeticException e) {
			System.out.println("Exception caught :"+e);
		}
		finally {
			System.out.println("final code executed");
		}
	}
}
