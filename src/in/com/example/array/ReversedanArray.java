package in.com.example.array;

public class ReversedanArray {

	public static void main(String[] args) {
		
		int[] arr = {23,24,25,26,27,28,29,30};
		
		int start = 0;
		int end = arr.length-1;
		
		while(start<end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
		 System.out.println("Reversed array");
		 for(int num : arr) {
			 System.out.print(num +"  ");
		 }
		
	}
	
}