package in.com.example.assignment;

import java.util.Map;
import java.util.stream.Collectors;

public class Problem7 {

	public static void main(String[] args) {
		
	String s = "Hello I am saimahesh Pothineedi Hello I am Pothineedi";
	
	Map<Character,Long> lettercount = s.toLowerCase().chars()
			.mapToObj(c -> (char) c)
			.filter(ch -> Character.isLetter(ch))
			.collect(Collectors.groupingBy(ch -> ch,Collectors.counting()));
	        System.out.println("Counting");
	        lettercount.forEach((ch,count)-> System.out.println(ch +"  "+count));

	}

}
