package in.com.example.streams;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountFrequencyofElememnt {

	public static void main(String[] args) {
		
		String sentence  = "Java  java code Api Java stream Java stream Java";
		
		Map<String,Long> count = Arrays.stream(sentence.split(" "))
			.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		
		System.out.println("counted words"+count);
				
				

	}

}
