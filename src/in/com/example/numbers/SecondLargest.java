package in.com.example.numbers;

public class SecondLargest {

	public static void main(String[] args) {
		
	 int arr[] = {11,12,13,14,15,16,17,18,19,20};
	 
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
