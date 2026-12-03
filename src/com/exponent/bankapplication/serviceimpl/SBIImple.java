package com.exponent.bankapplication.serviceimpl;


import java.util.Scanner;
import java.util.concurrent.atomic.LongAccumulator;

import com.exponent.bankapplication.model.Account;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.validation.Validation;

public class SBIImple implements RBI{
	
	Scanner sc=new Scanner(System.in);
	Account[] accounts=new Account[Constant.maxSize];
	int count=0;
	

	@Override
	public void createAccount() {
		
		
		System.out.println("How many accounts do you want to create?");
		int n=sc.nextInt();

	    if (count + n <= Constant.maxSize) {
		for(int i=0; i<n; i++) {
			Account ac=new Account();
		System.out.println("Enter Your name:");
		String name=sc.next();
		ac.setName(name);
		while (Validation.validateName(name )== false) {
			System.out.println("Invalid name! Enter again:");
		    name = sc.next();
		    }
		System.out.println("Your Name is:" +name);
		System.out.println(); 
		
		System.out.println("Enter your Adharcard number:");
		String adhar = sc.next();
       
		while (Validation.validateAdhar(adhar)==false) {
			System.out.println("Invalid Aadhaar number! Enter 12 digits:");
			adhar =sc.next();
		}
		ac.setAdharCardNumber(adhar);
		
		System.out.println("Your AdharCrd Number:" +adhar);
		System.out.println();
		
		System.out.println("Enter Your Pancard:");
		String pan = sc.next().toUpperCase();
		

		while (Validation.validatePan(pan) == false) {

		    System.out.println("Invalid PAN number! Enter again:");
		    pan = sc.next().toUpperCase();
		}
		ac.setPancard(pan);
		
		System.out.println("Your Pan card NUmber:" +pan);
		System.out.println();
		
		System.out.println("Enter your email Id:");
		String email = sc.next();

		while (Validation.validateEmail(email) == false) {

		    System.out.println("Invalid email! Enter again:");
		    email = sc.next();
		   
		}
		 ac.setEmail(email);
		 
		System.out.println("Your Email ID:" +email);
		System.out.println();
		
		System.out.println("Enter your contact number:");
		long contactNumber=Validation.getcontactNumber();
		ac.setContact(contactNumber);
		System.out.println();
		
		System.out.println("Enter Account opening amount:");
		ac.setAccountBalance(sc.nextDouble());
		long acNumber = Validation.getAccountNumber();
		ac.setAccountNumber(acNumber);
		accounts[count] = ac;
        count++;
		System.out.println();
		System.out.println("Your Account Number is: " +acNumber );
		System.out.println("Account creation successfully..!");
		//isaccounCreated = true;
		}
	    }
		}
	

	@Override
	public void showAccountDetails() {
		//if (isAccountCreated) {
			
		
		//System.out.println("Enter your account number to show your details:");
		//int accountNumber=sc.nextInt();
		//if (accountNumber==ac.getAccountNumber()) {
			//System.out.println(ac);
			for (Account ac : accounts) {
				if (ac != null) {
				
				System.out.println("==========Account Details=========");
				System.out.println("____________________________________________");
				System.out.println("|Account Number  |" +ac.getAccountNumber()   );
				System.out.println("|________________|__________________________|");
				System.out.println("|Name            |" +ac.getName()             );
				System.out.println("|________________|__________________________|");
				System.out.println("|Adhar Number    |" +ac.getAccountNumber()    );
				System.out.println("|________________|__________________________|");
				System.out.println("|Pan Card Number |" +ac.getPancard()          );
				System.out.println("|________________|__________________________|" );
				System.out.println("|Contact Number  |"+ac.getContact()            );
				System.out.println("|________________|__________________________|");
				System.out.println("|Email Id        |" +ac.getEmail()            );
				System.out.println("|________________|__________________________|");
				System.out.println("|Account Balance |"+ac.getAccountBalance()    );
				System.out.println("|________________|__________________________|");
				}
			}
			
		}
		//else {
			//System.out.println("Account is not created,please create one");
		//}
	//}

	@Override
	public void showAccountBalance() {
		System.out.println("Enter account number for show balance:");
		 long accountNumber=sc.nextLong();
		//if (isAccountCreated) {
		 boolean flag = false;
		 
		for (Account ac : accounts) {
			if (ac != null && ac.getAccountNumber() == accountNumber) {
				
				flag=true;
				
				System.out.println("Account Number: " + ac.getAccountNumber());
				System.out.println("Your Balance is:" + ac.getAccountBalance());	
				
				break;
			}
		}	
		if (flag == false) {
	        System.out.println("Account not found!");
	    }
	}
	
	@Override
	public void depositMoney() {
		System.out.println("Enter Your Account Number:");
		long acNumber=sc.nextLong();
		
		boolean flag=false;
		
		for (Account ac : accounts) {
			if (ac != null && ac.getAccountNumber() == acNumber) {
				flag=true;
		
		System.out.println("Enter your amount:");
		double amount=sc.nextDouble();
		if (amount>0) {
			
		double upadateBalance=ac.getAccountBalance()+amount;
		ac.setAccountBalance(upadateBalance);
		
		System.out.println("Deposit money successfully...!");
		System.out.println("Your available balance is:" +upadateBalance);
		
		}else {
			System.out.println("Invalid amount! Please enter a positive amount.");
		}
		break;
	}
}
		if (flag==false) {
			System.out.println("Account not found");
		}
	}


	@Override
	public void withdrawMoney() {
		System.out.println("Enter Your Account Number:");
		long acNumber=sc.nextLong();
		
		boolean flag=false;
		
		for (Account ac: accounts) {
			if (ac != null && ac.getAccountNumber() == acNumber) {
				flag =true;
			
		System.out.println("Enter your amount:");
		double amount=sc.nextDouble();
		if (amount>0) {
			
		
			if (amount<=2000) {
				
				if (amount<=ac.getAccountBalance()) {
					
				double updateBalance=ac.getAccountBalance()-amount;
				
			     ac.setAccountBalance(updateBalance);
			     
			System.out.println("Withdraw money successfully..!");
			
			System.out.println("Your available balance:"  +ac.getAccountBalance());
			
				
			}else {
			  System.out.println("Insufficient balance!");
	      }
			
		}else {
				System.out.println("maximmum withdrawal limit is 2000");
		}
		
		}else {
				
			System.out.println("Invalid amount! Please enter a positive amount.");
		}
			break;
			}		
	}
		
	if (flag == false) {
	        System.out.println("Account not found!");
		}
}
		
	
	

	
	@Override
	public void updateAccountDetails() {
		System.out.println("Enter your account number:");
		
		long accountNumber=sc.nextLong();
		
		boolean flag = false;
		
		//if (isAccountCreated) {
		for (Account ac : accounts) {
			if (ac != null && ac.getAccountNumber()== accountNumber) {
				
				 flag = true;
				 
			System.out.println("Account Number" +ac.getAccountNumber());
			System.out.println("1:Upadate Name");
			System.out.println("2:Upadate ContactNumber");
			System.out.println("3:Update Email");
			
			System.out.println("Enter your choice:");
			int choice=sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("Enter new name:");
				
				String name=sc.next();
				

                while (Validation.validateName(name) == false) {

                    System.out.println("Invalid name! Enter again:");
                    name = sc.next();
                }

                ac.setName(name);
                
				System.out.println("Name update successfully..!");
				break;
				
			case 2:
				System.out.println("Enter new contact number:");
				
				long contactNo=Validation.getcontactNumber();
				ac.setContact(contactNo);
				System.out.println("Contact number update successfully..!");
				break;
				
			case 3:
				System.out.println("Enter new EmailId:");
				
				String email=sc.next();
				
				while (Validation.validateEmail(email) == false) {

                    System.out.println("Invalid email! Enter again:");
                    email = sc.next();
                }

                ac.setEmail(email);

				System.out.println("Email update successfully..!");
				break;

			default:
				 System.out.println("Invalid choice!");
				break;
			}
			break;
		}
		
	}
		if (flag ==false){
			System.out.println("Account not found");
		}
	}


	@Override
	public void deleteAccount() {
		System.out.println("Enter Your Account Number:");
		long accountNumber=sc.nextLong();
		
		boolean flag=false;
		
		for (int i = 0; i < accounts.length; i++) {
			
			if (accounts[i] != null && accounts[i].getAccountNumber() == accountNumber) {
				
				flag=true;
				
				accounts[i]=null;
				
				System.out.println("Account Deleted Successfully...!");
				
				break;
			}
		}
		if (flag == false) { 
			
			System.out.println("Account not found");
		}
		
	}

}
