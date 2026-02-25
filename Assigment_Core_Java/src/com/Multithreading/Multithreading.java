 package com.Multithreading;

import sun.security.mscapi.CKeyStore.MY;

class Mythread extends Thread{
	
	String tname;
	
	
	Mythread(String name){
		this.tname = name;
	}
	
	public void rub() {
		for(int i =1; i<= 5 ; i++) {
			System.out.println(tname + "is running " +i);
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				System.out.println(e);
			}
		}
	}
}
 
public class Multithreading {

	public static void main(String[] args) {
		Mythread t1 = new Mythread("thread1");
		Mythread t2 = new Mythread("thread1");
		
		t1.start();
		t2.start();synchronized
	}
}
