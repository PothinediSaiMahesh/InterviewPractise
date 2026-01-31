package in.com.example.assignment;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Problem5 {

	public static void main(String[] args) {
		
	String s = "Hello I am Sai Mahesh Pothineedi ,hello welcome to channel";
	
	Map<String,Long> wordcount =  Arrays.stream(s.toLowerCase().split("\\s+"))
			.collect(Collectors.groupingBy(word -> word,Collectors.counting()));
	
	 System.out.println("Counting words");
	 
	 wordcount.forEach((word,count)->System.out.println(word+"   "+count));
	 
	 

	}

}
