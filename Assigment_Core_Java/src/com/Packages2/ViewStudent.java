package com.Packages2;

import com.Packages.StudentData;

public class ViewStudent {

	public static void main(String[] args) {
		
		StudentData s = new StudentData();
		
		System.out.println("name : "+s.name);
//		System.out.println("name : "+s.name1);
//		System.out.println("name : "+s.name2);
//		System.out.println("name : "+s.name3);
		
		s.showdetail();
	}
}
