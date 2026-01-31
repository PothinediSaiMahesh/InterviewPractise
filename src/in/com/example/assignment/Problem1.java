package in.com.example.assignment;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Problem1 {

	public static void main(String[] args) {
		
		List<String>  names = Arrays.asList("John","Alexandra","Ben","David","Christina"
				,"Amy");
		
		List<String> result = names.stream()
				.filter(num -> num.length()>=5)
				.sorted()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		         System.out.println(result);
		
		
		  
	}

}
