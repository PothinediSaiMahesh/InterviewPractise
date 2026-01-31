package in.sai.exception.exmaple;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program2 {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		boolean continuousDivision = true;
		
		while(continuousDivision) {
			try {
				System.out.println("Enter a numerator");
				int numerator = sc.nextInt();
				
				System.out.println("Enter demoniator");
				int denominator = sc.nextInt();
				
				
				int result = numerator/denominator;
				
				
			}catch(ArithmeticException ae) {
				System.out.println("Error Cannot divide by Zero");
			}catch(InputMismatchException ie) {
				System.out.println("Invalid Input");
				sc.next();
			}finally {
				System.out.println("Division Operation is completed \n");
			}
			System.out.println("Do you waant to Continue");
			String answer = sc.next();
			if(!answer.equalsIgnoreCase("yes")) {
				continuousDivision = false;
				
			}
			}
		sc.close();
		System.out.println("Program End");
		
	}
}