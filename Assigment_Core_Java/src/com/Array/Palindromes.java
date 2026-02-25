package com.Array;

import java.util.Scanner;


public class Palindromes {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a string : ");
		String a = sc.nextLine();
		
		String reversed = "";
		
		for(int i = a.length()-1 ; i>=0 ; i--) {
			reversed = reversed + a.charAt(i);
		}
		
		System.out.println("reversed string : "+reversed);
		
		if(a.equals(reversed)) {
			System.out.println("it is a palindrome");
		}
		else {
			System.out.println("it is not palindrome 	");
		}
		
	}
}
