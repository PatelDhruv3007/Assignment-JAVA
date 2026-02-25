package com.control;

import java.util.Scanner;

public class Lab2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		
		System.out.println("==== your choice ====");
		System.out.println("1.addition");
		System.out.println("2.substraction");
		System.out.println("3.multiplication");
		System.out.println("4.division");
		System.out.println("Choose the option between 1 to 4 : ");
		int choice = sc.nextInt();
		
		System.out.println("Enter first number : ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter second number : ");
		int num2 = sc.nextInt();
		
		switch (choice) {
		case 1: {
			
			System.out.println("addition is = "+(num1 +num2) );
			break;
		}
		case 2: {
					
					System.out.println("substraction is = "+(num1 - num2) );
					break;
				}
		case 3: {
			
			System.out.println("multiplication is = "+(num1 * num2) );
			break;
		}
		case 4: {
					if (num2 != 0) {
						System.out.println("division is = "+(num1 / num2) );
					}
					else {
						System.out.println("divion is not possible by zero");
					}
					break;
				}
		default:
			System.out.println("invalid choice!");
		}
		
	}
}
