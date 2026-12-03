package com.exponent.bankapplication.fileOperation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.exponent.bankapplication.model.Account;

public class FileOperation {
	
	public static void saveAccountDetails(Account ac) throws IOException {
		
		FileWriter fileWriter=new FileWriter("account.txt",true);
			BufferedWriter bufferedWriter=new BufferedWriter(fileWriter);
			bufferedWriter.write(ac.getAccountNumber() + " " + ac.getName()+ " "+ac.getAdharCardNumber());
		    bufferedWriter.newLine();
		    bufferedWriter.close();
		    System.out.println("Account Details Added..!");
		}
	
	public static void getAllAccounts() throws IOException {
		FileReader fileReader=new FileReader("Account.txt");
		BufferedReader bufferedReader=new BufferedReader(fileReader);
		String data;
		System.out.println("****************************************");
		System.out.println("===========All Account Data=============");
		System.out.println("****************************************");
		while ((data=bufferedReader.readLine()) != null) {
			System.out.println(data);
		}
		bufferedReader.close();
	}
	public static void fileInformation() {
		File file=new File("account.txt");
		System.out.println(file.getName());
		System.out.println(file.getPath());
		System.out.println(file.getTotalSpace());
		System.out.println(file.getUsableSpace());
	}
	private static void backupFile() throws IOException {
		FileInputStream fis=new FileInputStream("Account.txt");
		FileOutputStream fos=new FileOutputStream("Account_backup.txt");
		int data;
		while ((data = fis.read()) !=-1) {
			fos.write(data);
		}
		fis.close();
		fos.close();
		System.out.println("Backup File Created...!");
		}
	
		public static void deleteFile() {
			File file=new File("account.txt");
			if (file.exists()) {
				if (file.delete()) {
					System.out.println("File Deleted Successfully....!");
				}
				else {
					System.out.println("File Not Deleted");
				}
			}
		}
	}


