package in.com.example.assignment;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Problem3 {

	public static void main(String[] args) {
		
	String sentence = "Our channel provides Amazing Automation content for Java and Selenium learners and professionals";

	List<String> result =(List<String>) Arrays.stream(sentence.split("\\s+"))
			.filter(word -> word.toLowerCase().startsWith("a"))
			.map(String::toLowerCase)
			.map(word -> new StringBuilder(word).reverse().toString())
			.sorted(Comparator.comparingInt(String::length))
			.collect(Collectors.toList());
	
	result.forEach(word -> System.out.println(word +""+word.length()));
	}

}
