package com.Array;

public class Comparision {

	public static void main(String[] args) {
		
		String s1="hello";
		String s2="hello";
		String s3="Hello";
		
		System.out.println("Using equals() method");
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		
		System.out.println("Using compareto() method");
		System.out.println(s1.compareTo(s2));
		System.out.println(s1.compareTo(s3));

	}
}
