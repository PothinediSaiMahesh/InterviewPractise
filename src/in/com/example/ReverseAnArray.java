package in.com.example;

public class ReverseAnArray {

	public static void main(String[] args) {
		
		Integer[] arr = {34,35,36,37,38,39,40};
		//List<Integer> list = Arrays.asList(arr);
		
	    int start = 0;
	    int end = arr.length-1;
	    
	    while(start<end) {
	    	int temp = arr[start];
	    	arr[start]= arr[end];
	    	arr[end] = temp;
	    	
	    	start++;
	    	end--;
	    }
	    
	        System.out.println("Reversed Arrays is");
	        for(int num : arr) {
	        	System.out.print(num+" ");
	        }
	}
}