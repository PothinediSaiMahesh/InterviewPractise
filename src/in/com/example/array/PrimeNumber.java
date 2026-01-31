package in.com.example.array;

public class PrimeNumber {

	public static void main(String[] args) {
		int [] arr = {21,22,23,24,25,26,27,28,29,30};
		System.out.println("Prime numbers are");
		for(int num=2;num<=200;num++) {
			boolean isPrime = true;
		for(int i=2;i<Math.sqrt(i);i++) {
			if(i%2==0) {
				isPrime = false;
				break;
			}
		}
		  for(int nun : arr) {
			  System.out.print(nun+" ");
		  }
		}
		
	}
}