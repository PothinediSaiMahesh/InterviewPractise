package in.com.example.streams;

import java.util.Arrays;
import java.util.List;

public class MaximumNumber {

	public static void main(String[] args) {
		
		List<Integer> sum = Arrays.asList(2,34,56,67,1111);
		
		int maxnum  = sum.stream()
				     .min(Integer::compare)
				     .get();
		
		System.out.println("maximun number is"+maxnum);

	}

}
