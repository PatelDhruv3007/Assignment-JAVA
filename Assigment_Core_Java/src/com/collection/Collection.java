package com.collection;

import java.util.ArrayList;
import java.util.LinkedList;

public class Collection {




	public static void main(String[] args) {
		
		ArrayList<String> arraylist = new ArrayList<>();
		
		arraylist.add("java");
		arraylist.add("puthon");
		arraylist.add("PHP");
		System.out.println("array elemrnt :");
		for (String language : arraylist) {
			System.out.println(language);
		}
		
		LinkedList<String> linkedlist = new LinkedList<>();
		
		linkedlist.add("spring");
		linkedlist.add("react");
		linkedlist.add("django");
		System.out.print("linkedlist elemrnt :");
		for (String libraries : linkedlist) {
			System.out.println(libraries);
		}
	}
}

