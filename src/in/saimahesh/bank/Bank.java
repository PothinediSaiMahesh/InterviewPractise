package in.saimahesh.bank;

public class Bank {
	
	static int currentBalance= 1000;
	public static void greetCustomer() {
		System.out.println("Hello Customer Welcome to the Banking");
	}
	//Deposit
	public static void deposit(int amount) {
		currentBalance = currentBalance+amount;	
	}
	public static  void withdrawl(int amount) {
		currentBalance = currentBalance - amount;	
	}
	public int  getCurrentBalance() {
		return currentBalance;
	}
	   public static void main(String[] args) {
		   
		   Bank.greetCustomer();
		   Bank bank = new Bank();
		   System.out.println(bank.getCurrentBalance());
		   bank.deposit(500);
		   System.out.println(bank.getCurrentBalance());
		   bank.withdrawl(300);
		   System.out.println(bank.getCurrentBalance());
		  
		   
	}

           
}
