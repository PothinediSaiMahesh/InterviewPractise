package in.com.example.streams;

import java.util.Arrays;
import java.util.List;

public class FindTheSum {

	public static void main(String[] args) {
		
		List<Integer> sum = Arrays.asList(3,4,5,6,6,78);
		
		  int  sum1 = sum.stream()
				              .mapToInt(n->n)
				              .sum();
		  
		  System.out.println(sum1);

	}

}
