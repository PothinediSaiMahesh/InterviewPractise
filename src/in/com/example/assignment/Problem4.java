package in.com.example.assignment;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Problem4 {

	public static void main(String[] args) {
		
	String sentence  = "Our channel provides Amazing automation content for  Java and selenium learners and professionals";

	List<String> string = (List<String>) Arrays.stream(sentence.split("\\s+"))
			.filter(word -> word.toLowerCase().startsWith("a"))
			.map(String::toUpperCase)
			.map(word -> new StringBuilder(word).reverse().toString())
			.sorted(Comparator.comparingInt(String::length))
			.collect(Collectors.toList());
	
	string.forEach(word -> System.out.println(word+" "+word.length()));
	
			
	                 
	}

}
