package in.sai.inheritance.bank;

public class BankAccount {
	
	public long accountNumber;
	
	public String holderName;
	
	public double balance;

	
	
	
	public void deposit(int amount) {
		if(amount >0) {
			balance = balance+amount;
		}else {
			System.out.println("Deposit amount must be positive");
		}
		
	}
	
	public void withdraw(double amount) {
		if(amount>0 && amount <=balance) {
		balance = balance - amount;
		System.out.println("Withdrawn"+amount);	
	
		
		}else {
			System.out.println("Insufficient amount");
		}
		
	}
	   public double getBalance() {
		   return balance;
	   }
	   
	   public void displayDetails() {
		   System.out.println("Account Holder name"+holderName);
		   System.out.println("Account Number"+accountNumber);
		   System.out.println("Account balance"+balance);
	   }

	   public long getAccountNumber() {
		return accountNumber;
	}

	   public void setAccountNumber(long accountNumber) {
		   this.accountNumber = accountNumber;
	   }

	   public String getHolderName() {
		   return holderName;
	   }

	   public void setHolderName(String holderName) {
		   this.holderName = holderName;
	   }

	   public void setBalance(double balance) {
		   this.balance = balance;
	   }

	   @Override
	   public String toString() {
		return "BankAccount [accountNumber=" + accountNumber + ", holderName=" + holderName + ", balance=" + balance
				+ "]";
	   }

	  
}


