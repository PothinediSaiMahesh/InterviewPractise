package in.com.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfelements {

	public static void main(String[] args) {
		
	  List<String> fruits =Arrays.asList("apple","banana","apple","apple","banana","mango");
	  Map<String,Long> freq = fruits.stream()
			 .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
      
    System.out.println(freq);
   
	}
}