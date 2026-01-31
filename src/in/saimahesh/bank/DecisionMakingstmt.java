package in.saimahesh.bank;

public class DecisionMakingstmt {
     
	 public static void main(String[] args) {
		 int age = 17;
		 if(age > 18) {
			 System.out.println("You are eligible for voting ");
		 }else if(age ==18) {
			 System.out.println("You are are also eligible"); 
		 }else if(age == 17) {
			 System.out.println("you need to wait 1 year to participating in Voting ");
		 }
		 else {
			 System.out.println("You are not elible for voting");
		 }
		
	}
}
