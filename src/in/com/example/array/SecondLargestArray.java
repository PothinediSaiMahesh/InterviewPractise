package in.com.example.array;

public class SecondLargestArray {

	public static void main(String[] args) {
		
		int[] arr = {898,676,545,343,454,232};
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int num : arr) {
			if(num > largest) {
				secondLargest = largest;
				largest = num;
			}else if(num > secondLargest && num != largest) {
				secondLargest = num;
				
			}
		}
		  System.out.println(largest);
		  System.out.println(secondLargest);
		
	}
}
