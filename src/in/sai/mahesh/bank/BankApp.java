package in.sai.mahesh.bank;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankApp {
	
	public static Map<Long,Account> accounts = new HashMap<>();

	public static void main(String[] args) {
	
		 Scanner sc = new Scanner(System.in);
	        System.out.println("Hello Welcome to SBI Bank, Palakollu");
	        while(true) {
	      System.out.println("\n1.Create Accont  2.Deposit  3.withdraw   4.Display  5.Exit ");
	      int choice = sc.nextInt();
	
		switch(choice) {
		//Create Account 
		case 1:
			System.out.println("Enter Account Number");
			long accNo = sc.nextLong();
			sc.nextLine();
			System.out.println("Enter Account Holder Name");
			String name = sc.nextLine();
			System.out.println("Enter Initial Amount");
			double bal = sc.nextDouble();
			accounts.put(accNo, new Account(accNo,name,bal));
			System.out.println("Account Created Successfully");
			break;
		//Deposit Into the Account
		case 2 :
		    System.out.println("Enter Account Number");
		    accNo =  sc.nextLong();
		    System.out.println("Enter Amount");
		    double amt = sc.nextDouble();
		    accounts.get(accNo).deposit(amt);
		    System.out.println("Amount Deposited Successfully");
		    break;
		//With draw Amount
		case 3:
			System.out.println("Enter Account Number");
			accNo = sc.nextLong();
			System.out.println("Enter With draw amount");
			amt= sc.nextDouble();
			accounts.get(accNo).withdraw(amt);
			System.out.println("Amount with draw Successfully");
			break;
		//Display Amount
		case 4:
			accounts.values().forEach(Account::display);
			break;
		//Exit  
		case 5:
			System.out.println("Thank you for Banking visit Again");
			sc.close();
			System.exit(0);
		 
			
		}
	}
		

	}

}
