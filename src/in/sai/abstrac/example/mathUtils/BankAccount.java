package in.sai.abstrac.example.mathUtils;

import in.sai.abstrac.example.Bank;

public class BankAccount {
	
	static String bankName = "SBI Bank";
	String accountHolder  = "pothineedi Sai Mahesh Naidu";
	
	
	public static String bankName() {
		return bankName;
		
	}
	
	public void accountDetails() {
		System.out.println("BankName   "+bankName());
		System.out.println("Account Holder Name   "+accountHolder);
	}
	
	public static void main(String[] args) {
		BankAccount.bankName();
		new BankAccount().accountDetails();//Anonymous object
	}
	 

}
