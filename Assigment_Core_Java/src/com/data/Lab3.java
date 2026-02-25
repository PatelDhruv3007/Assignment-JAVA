package com.data;

import java.util.Scanner;

public class Lab3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num1,num2;
		
		System.out.println("Enter the value of first number :");
		num1 = sc.nextInt();
		
		System.out.println("Enter the value of second number :");
		num2 = sc.nextInt();
		
		System.out.println("----------arithmetic operator----------");
		System.out.println("Addition : "+(num1+num2));
		System.out.println("Substraction :"+(num1-num2));
		System.out.println("Multiplication :"+(num1*num2));
		System.out.println("Division :"+(num1/num2));
		
		System.out.println("----------relational operator----------");
		System.out.println("num1 > num2 :"+(num1 > num2));
		System.out.println("num1 < num2 :"+(num1 < num2));
		System.out.println("num1 => num2 :"+(num1 >= num2));
		System.out.println("num1 <= num2 :"+(num1 <= num2));
		System.out.println("num1 == num2 :"+(num1 == num2));
		System.out.println("num1 != num2 :"+(num1 != num2));
		
	}
}
