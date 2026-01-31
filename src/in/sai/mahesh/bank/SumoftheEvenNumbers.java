package in.sai.mahesh.bank;

public class SumoftheEvenNumbers {

	public static void main(String[] args) {
		int sum = 0;
		int i = 40;
		while(i<=80) {
			if(i%2==0) {
				sum = sum +i;
				i = i+2;
			}
			
	
		 System.out.println(sum);
	}
	}
}