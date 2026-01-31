package in.sai.inheritance.bank;

public class SavingAccount extends BankAccount{
	
	private static final double min_balance=1000;
	public double intrestRate;
	
	@Override
	public void withdraw(double amount) {
		if(balance-amount >=min_balance) {
			super.withdraw(amount);
		}else {
			System.out.println("Minimum balance must be maintained");
		}
			
		}
		
	}
	


