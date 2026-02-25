package com.interfaces;

interface payment{
	void pay(double amount) ;
}

class CreditCard implements payment{
	
	public void pay(double amount) {
		System.out.println("Payment of "+amount+" done by using Credit Card");
	}
}
class UpiPayment implements payment{
	
	public void pay(double amount) {
		System.out.println("Payment of "+amount+" done by using UPI");
	}
}

public class PaymentGateway {

	public static void main(String[] args) {
		payment p1 = new CreditCard();
		p1.pay(3000);
		
		payment p2 = new UpiPayment();
		p2.pay(5000);
	}
}
