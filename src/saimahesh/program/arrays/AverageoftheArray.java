package saimahesh.program.arrays;

public class AverageoftheArray {

	public static void main(String[] args) {
		int [] number2 =new int []{2,5,3,9,6};
		int total =0;
		for(int num :number2) {
			total +=num;
		}
		int average =total/number2.length;
		
		System.out.println(average);
		

	}

}
