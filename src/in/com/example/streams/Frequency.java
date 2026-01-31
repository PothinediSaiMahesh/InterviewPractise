package in.com.example.streams;

import java.util.stream.Collectors;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Frequency {

	public static void main(String[] args) {
	
	String input = "mahesh";
	Character result = input.chars()
	.mapToObj(c->(char)c)
	.collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
	.entrySet()
	.stream()
	.filter(e -> e.getValue()==1)
	.map(Map.Entry::getKey)
	.findFirst()
	.get();
	System.out.println(result);
	 
	}
}