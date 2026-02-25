package com.Array;

import java.util.Iterator;
import java.util.Scanner;

public class AddandSub {

	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int row,col;
		
		System.out.print("Enter the number of row :");
		row = sc.nextInt();
		
		System.out.print("Enter the number of col :");
		col = sc.nextInt();
		
		int[][] matrix1 =new int[row][col]; 
		int[][] matrix2 =new int[row][col];
		int[][] add =new int[row][col];
		int[][] sub =new int[row][col];
		
		System.out.print("Enter element of matrix 1 : ");
		for(int i=0;i<row;i++) {
			for(int j = 0 ; j<col ; j++) {
				matrix1[i][j]= sc.nextInt();
			}
		}
		
		System.out.print("Enter element of matrix 2 : ");
		for(int i=0;i<row;i++) {
			for(int j = 0 ; j<col ; j++) {
				matrix2[i][j]= sc.nextInt();
			}
		}
		
		
		for(int i=0;i<row;i++) {
			for(int j = 0 ; j<col ; j++) {
				add[i][j] = matrix1[i][j] + matrix2[i][j];
				sub[i][j] = matrix1[i][j] - matrix2[i][j];
			}
		}
		
		
		//matrix addition
		System.out.print("Matrix addition ");
		for(int i=0;i<row;i++) {
			for(int j = 0 ; j<col ; j++) {
				System.out.println(add[i][j] + "");
			}
			System.out.println(" ");
		}
		
		//matrix substraction
				System.out.print("Matrix substraction ");
				for(int i=0;i<row;i++) {
					for(int j = 0 ; j<col ; j++) {
						System.out.println(sub[i][j] + "");
					}
					System.out.println(" ");
				}
		
		
	}
}
