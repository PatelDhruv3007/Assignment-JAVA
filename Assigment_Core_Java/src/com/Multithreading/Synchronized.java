package com.Multithreading;

class Ticket{
	 private int availabletickets = 5;

	    public void bookTicket(int tickets) {

	        synchronized (this) {

	            System.out.println(Thread.currentThread().getName() + " is trying to book " + tickets + " tickets.");

	            if (availabletickets >= tickets) {

	                System.out.println("Booking successful for "+ Thread.currentThread().getName());

	                availabletickets -= tickets;

	                System.out.println("Tickets left: " + availabletickets);
	            } 
	            else {
	                System.out.println("Not enough tickets for "+ Thread.currentThread().getName());
	            }
	        }
	    }
}
class Booking extends Thread{
	Ticket counter;
	int tickets;
	
	public Booking(Ticket counter,String name, int tickets) {
		super(name);
		this.counter = counter;
		this.tickets = tickets;
	}
	
	public void run() {
		counter.bookTicket(tickets);
	}
}

public class Synchronized {
	
	public static void main(String[] args) {
		Ticket counter = new Ticket();
		
		
		Booking t1 = new Booking(counter, "user1", 4);
		Booking t2 = new Booking(counter, "user2", 4);
		
		t1.start();
		t2.start();
	}

}
