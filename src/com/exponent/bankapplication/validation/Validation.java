package com.exponent.bankapplication.validation;

import java.util.Scanner;
import java.util.jar.Attributes.Name;

public class Validation {
	
	static Scanner sc=new Scanner(System.in); 
	
	public static long getAccountNumber() {
		
		long accountNumber=(long) (Math.random()* Math.pow(10, 12));
		return accountNumber;
		}
	
	public static long getcontactNumber() {
		
		System.out.println("Enter your 10 digit contact number: ");
		
		long contactNumber=sc.nextLong();
		
		if (contactNumber >= 6000000000L &&
			    contactNumber <= 9999999999L) {
			
			return contactNumber;
		}
		else {
			System.out.println("Invalid number");
		}
		return getcontactNumber();
		
	}
	
	public static boolean validateName(String name) {
		if (name.matches("[a-zA-Z]+")) {
			return true;	
		}
		else {
			return false;
		}
	}
	public static boolean validateAdhar(String adhar) {
		
		if (adhar.matches("[0-9]{12}")) {
			return true;
		}
		else {
			return false;
		}
	}
		
	public static boolean validatePan(String pan) {
		if (pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
			return true;
		}
		else {
			return false;
		}
	}	
		public static boolean validateEmail(String email) {
			if (email.matches("[a-z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
				return true;
			}
			else {
				return false;
			}
		}
	}


