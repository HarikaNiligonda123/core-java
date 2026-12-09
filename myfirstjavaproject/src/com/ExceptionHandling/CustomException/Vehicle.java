package com.ExceptionHandling.CustomException;

import java.util.Scanner;
class InvalidLicenseException extends Exception{

	public InvalidLicenseException() {
		super();
	}
	
}
class InvalidAgeForRegistrationException extends Exception{

	public InvalidAgeForRegistrationException() {
		super();
	}
	
}
class DrivingTestNotQualifiedException extends Exception{

	public DrivingTestNotQualifiedException() {
		super();
	}
	
}
class InsufficientAmountException extends Exception{

	public InsufficientAmountException() {
		super();
	}
	
}

public class Vehicle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter customer Age : ");
			int CustomerAge = sc.nextInt();
			if(CustomerAge>=18) {
				System.out.println("Your Age is matched");
			} else {
				throw new InvalidAgeForRegistrationException();
			}
			try {
				System.out.println("Enter license Number : ");
				String licen_no = sc.next();
				if(licen_no.length()>=8) {
					System.out.println("your license number valid");
				}else {
					throw new InvalidLicenseException();
				}
				try {
					System.out.println("Enter your driving test status : ");
					boolean status = sc.nextBoolean();
					if(status) {
						System.out.println("Your driving status is valid");
					} else {
						throw new DrivingTestNotQualifiedException();
					}
					try {
						System.out.println("Enter Amount for registration : ");
						int Amount = sc.nextInt();
						if(Amount>1500) {
							System.out.println("Amount is valid for registration");
							System.out.println("Registration Successful");
						} else {
							throw new InsufficientAmountException();
						}
						
					}catch(InsufficientAmountException e) {
						System.out.println("your Amount is very low!!!");
						System.out.println("Registration UnSuccessful");
					}
				}catch(DrivingTestNotQualifiedException e) {
					System.out.println("You are driving status is not valid");
					System.out.println("Registration UnSuccessful");
				}
			}catch(InvalidLicenseException e) {
				System.out.println("your license is invalid");
				System.out.println("Registration UnSuccessful");
			}
			
		}catch(InvalidAgeForRegistrationException e) {
			System.out.println("Your Age is invalid");
			System.out.println("Registration UnSuccessful");
		}
		
		
	}

}
