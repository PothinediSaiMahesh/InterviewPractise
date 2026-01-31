package in.com.example.stream1;

import java.util.Arrays;
import java.util.Comparator;

public class StreamArray {

	public static void main(String[] args) {
		
		Integer[] numbers = {12,13,14,15,16,17,18,19,20};
		
		  int count = (int) Arrays.stream(numbers)
				  .filter(n->n%2==0)
				  .sorted((Comparator.reverseOrder()))
				  .map( t -> {
					  String s = "";
					  for(int i=0;i<=t;i++)
						  s += "*";
					  return s;  
				  })
				  .peek(System.out::println)
				  .count();
		  
		  System.out.println(count);
	}

}
