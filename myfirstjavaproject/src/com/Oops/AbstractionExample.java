package com.Oops;
 abstract class Payment {
	 abstract void makepayment();   // hiding the details and giving access to the class who extends this abstract class
	  void displayMessage() {
		  System.out.println("Message displayed");
	}
 }
 class Upi_Payment extends Payment {

	@Override
	void makepayment() {
		// TODO Auto-generated method stub
		System.out.println("payment mode UPI");
	}

	@Override
	void displayMessage() {
		// TODO Auto-generated method stub
		System.out.println("UPI Payment Message is displayed");
	}
	 
 }
 class CreditCard extends Payment{

	@Override
	void makepayment() {
		// TODO Auto-generated method stub
		System.out.println("Payment mode credit card");
	}
	@Override
	void displayMessage() {
		// TODO Auto-generated method stub
		System.out.println("Credit card  Payment Message is displayed");
	}
	 
 }
 class NetBanking extends Payment{

	@Override
	void makepayment() {
		// TODO Auto-generated method stub
		System.out.println("payment mode Netbanking");
	}
	@Override
	void displayMessage() {
		// TODO Auto-generated method stub
		System.out.println("Net_Banking Message is displayed");
	}
	 
 }

public class AbstractionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Payment obj1=new Upi_Payment();
		obj1.makepayment();
		obj1.displayMessage();
	
		
		Payment obj2=new CreditCard();
		obj2.makepayment();
		obj2.displayMessage();
		
		Payment obj3=new NetBanking();
		obj3.makepayment();
		obj3.displayMessage();
		

	}

}
