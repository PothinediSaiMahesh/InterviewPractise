package in.com.example.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindTheSecondHighNumber {

	public static void main(String[] args) {
		
		List<Integer> num  = Arrays.asList(12,23,45,67,77,78);
		
		int result  = num.stream()
				     .sorted(Comparator.reverseOrder())
				     .skip(1)
				     .findFirst()
				     .get();
		
		System.out.println(result);
				    

	}

}
