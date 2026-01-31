package in.com.example.numbers;

public class PrimeNumbers {

	public static void main(String[] args) {
		
		System.out.println("Prime Numbers Are");
		
		for(int num=2;num<=200;num++) {
			boolean isPrime = true;
		for(int i=2;i<Math.sqrt(i);i++) {
			if(num%i==0) {
				isPrime = false;
				break;
			}
		}
		  if(isPrime)
		  System.out.println(num+" ");
		}
		
	}
	
}