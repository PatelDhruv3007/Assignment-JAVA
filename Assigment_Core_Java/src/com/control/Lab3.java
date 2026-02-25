package com.control;

import java.util.Iterator;
import java.util.Scanner;

public class Lab3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the term number : ");
		int n = sc.nextInt();
		
		int first =0 ,second=1;
		
		for(int  i=1;i <= n;i++) {
			System.out.print(first +" ");
			
			int next = first + second;
			first  = second;
			second = next;
		}
	}
}
