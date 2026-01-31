package in.com.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Uppercase {

	public static void main(String[] args) {
		
		List<String> string = Arrays.asList("mahesh","sai","pavan","mani","manojO");
		
		List<String> result = string.stream()
				         .map(String::toUpperCase)
				         .collect(Collectors.toList());
		
		System.out.println("Uppercase staring s are"+result);
	}

}
