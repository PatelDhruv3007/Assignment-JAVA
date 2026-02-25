package com.Exception;

public class Exception2 {

	public static void main(String[] args) {
		
		
		try {
			
			int arr[] = new int [11];
			arr[11] = 10;
			
			int ans = 1293/0;
			System.out.println("Result :"+ans);
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception caught :"+e);
		}
		
		catch (ArithmeticException e) {
			System.out.println("Exception caught :"+e);
		}
		
		finally {
			System.out.println("final code executed");
		}
	}
}
