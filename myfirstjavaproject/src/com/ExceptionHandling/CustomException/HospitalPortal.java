package com.ExceptionHandling.CustomException;

import java.util.Scanner;

class AmountException extends Exception {

	AmountException(int s) {
		super();
	}
}

class IdException extends Exception {
	IdException() {
		super();
	}
}
class ReasonInvalidException extends Exception{
	ReasonInvalidException(){
		super();
	}
}

public class HospitalPortal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
	
			try {
			System.out.println("Enter the patient id : ");
			int patient_id = sc.nextInt();
			if(patient_id>0) {
				System.out.println("Patient id : " + patient_id);
			} else {
				throw new IdException();
			}
			} catch(IdException e) {
				System.out.println("Invalid id");
			}
			try {
			System.out.println("Enter the reason : ");
			String reason = sc.next();
			if(reason!=null  && !reason.matches(".*[0-9].*")) {
				System.out.println("The reason is : " + reason);
			} else {
				throw new ReasonInvalidException();
			}
			} catch(ReasonInvalidException e) {
				System.out.println("Reason Invalid");
			}
//			System.out.println("Enter the Amount : ");
//			int Amount = sc.nextInt();
			try {
				System.out.println("Enter the Amount : ");
				int Amount = sc.nextInt();
				if (Amount > 0) {
					System.out.println("Amount : " + Amount);

				} else {
					throw new AmountException(Amount);
				}
			} catch (AmountException e) {
				System.out.println("Invalid Amount");
			}
		} 

	}


