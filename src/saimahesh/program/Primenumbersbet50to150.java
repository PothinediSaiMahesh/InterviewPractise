package saimahesh.program;

public class Primenumbersbet50to150 {

	public static void main(String[] args) {
		int num=50;
		while(num <= 150) {
			if(isPrime(num)) {
				System.out.println(num+" ");
				
			}
			num++;
		}

	}
	public static boolean isPrime(int num) {
		if(num<=1) {
			return false;
			
		}
		for(int i=2;i<Math.sqrt(num);i++) {
			if(num%i==0){
				return false;
			}
	}
		return true;

}

}
