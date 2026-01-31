package in.sai.mahesh.bank;

public class Account {
	
	private long accNo;
	
	private String name;
	
	private double balance; 
	
	
	public Account(long accNo,String name,double balance) {
		
		this.accNo = accNo;
		this.name = name;
		this.balance = balance;
		
	}
	   public void deposit(double amount) {
		   balance += amount;
		   System.out.println("Amount deposited Succesfully");
		   
	   }
	   
	   public void withdraw(double amount) {
		   if(amount <= balance) {
			   balance = amount;
			   System.out.println("Amount withdraw Successfully");
		   }else {
			   System.out.println("Insufficient funds in your Account");
		   }
		   
	   }
	   
	   public void display() {
		   
		   System.out.println("AccountNo: "+accNo+",Name :"+name+", AccountBalance"+balance);
	   }
	
	
	

}
