package in.sai.mahesh.multithreading;

public class TerenaryOperator {

	public static void main(String[] args) {
		
		int i = 1;
		int j = 10;
		int max;
		
		max = (i>j)?i:j;
		
		System.out.println(max);
		
		int number = 20;
		
		System.out.println((number%2==0)?"it is a even number":"it is a odd number");
		
        int number1 = 1;
        
        System.out.println((number1 ==0)?"zero":(number1>0)?"positive":"negitive");
	}

}
