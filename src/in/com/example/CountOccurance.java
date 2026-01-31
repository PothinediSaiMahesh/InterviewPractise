package in.com.example;

import java.util.HashMap;
import java.util.Map;

public class CountOccurance {

	public static void main(String[] args) {
		
		String s = "banana";
		Map<Character,Integer> map = new HashMap<>();
		
		for(char c : s.toCharArray()) {
			map.put(c,map.getOrDefault(c,0)+1);
		}
		    
		System.out.println(map);
	}
	
}
