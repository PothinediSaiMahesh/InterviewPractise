package in.com.example;

public class Palindrome {

	public static void main(String[] args) {
		
//		String str = "madam";
//		String rev = new StringBuilder(str).reverse().toString();
//		if(str.equals(rev)) {
//			System.out.println("This is A palindrome number");
//		}else {
//			System.out.println("This is not a palindrome number");
//		}
		
		String str = "saimahesh pothineedi";
		String rev = "";
		
		for(int i=str.length()-1;i>=0;i--) {
			rev += str.charAt(i);
		}
			if(str.equals(rev)) {
				System.out.println("This is a Palindrome ");
			}else
				System.out.println("Not A palindrome");
		}
			
		}
		 
		
	 


