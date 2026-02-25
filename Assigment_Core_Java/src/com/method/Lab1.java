package com.method;

public class Lab1 {
	
	public static  int maximum(int a,int b,int c) {
		int max ;
		
		if (a>b & a>c) {
			max =a;
		}
		else if (b>c) {
			max = b;
		}
		else {
			max = c;
		}
		
		return max;
	}

	
	public static void main(String[] args) {
		int result = maximum(100,20,30);	
		System.out.println("Maximun number is :"+result);
	}


	
}
