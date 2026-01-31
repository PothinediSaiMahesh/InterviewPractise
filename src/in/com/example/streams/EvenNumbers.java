package in.com.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenNumbers {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(23,24,56,78,86,84);
		              
		List<Integer> even = list.stream()
				             .filter(n -> n%2==0)
				             .collect(Collectors.toList());
		
		System.out.println("Even Numbers are:"+even);
	}

}
