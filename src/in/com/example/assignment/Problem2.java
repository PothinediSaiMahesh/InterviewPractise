package in.com.example.assignment;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Problem2 {

	public static void main(String[] args) {
		
		int[] numbers = {3,6,1,8,5,10,7};
		
		List<Integer> evenSquares = Arrays.stream(numbers)
				.filter(n -> n%2==0)
                .map(n -> n*n)
                .sorted()
                .boxed()
                .collect(Collectors.toList());
		
		System.out.println("Even Squares"+evenSquares);
                 
		long count = evenSquares.size();
		System.out.println(count);
				

	}

}
