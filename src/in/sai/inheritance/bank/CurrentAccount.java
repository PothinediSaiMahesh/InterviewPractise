package in.sai.inheritance.bank;

public class CurrentAccount extends BankAccount{
	
	double overdraftLimit;
	
	
	public void setoverdraftLimit(double overdraftLimit) {
		this.overdraftLimit = overdraftLimit;
	}
	
	@Override
	public void withdraw(double amount) {
		if(amount>0 && (balance-amount) >= -overdraftLimit) {
			balance = balance - amount;
			System.out.println("withdrawn"+amount);
		}else {
			System.out.println("Over draft limit exceeded");
		}
		
		
	}

	
		
	

}
