package saimahesh.program.arrays;

public class MaxNumberInTheArray {

	public static void main(String[] args) {
		int [] numbers = {23,56,78,95,34,90,7654};
		int max =numbers[0];
		int maxIndex =0;
		for(int i=1;i<numbers.length;i++) {
			if(numbers[i]>max) {
				max =numbers[i];
				maxIndex=i;
			}
			
		}
		System.out.println("max numbers is"+max +"and index is"+maxIndex);
		

	}

}
