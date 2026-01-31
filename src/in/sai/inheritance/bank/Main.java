package in.sai.inheritance.bank;

public class Main {

	public static void main(String[] args) {
		
		
   System.out.println("----------------------Saving Account -----------------------------");
   SavingAccount sa  = new SavingAccount();
   sa.setAccountNumber(884249203);
   sa.setHolderName("Pothinedi Sai Mahesh");
   sa.setBalance(10000000.0);
   sa.withdraw(3000);
   sa.deposit(10000);
   sa.displayDetails();
   
   System.out.println("--------------------Cuurent Account ------------------------------");
   CurrentAccount ca = new CurrentAccount();
   ca.setAccountNumber(4088424);
   ca.setBalance(100000);
   ca.deposit(2000);
   ca.setoverdraftLimit(1000);
   ca.withdraw(2500);
   ca.withdraw(800);
   ca.displayDetails();
   System.out.println("-----------------------------------------------------------------");
   
	}

}
