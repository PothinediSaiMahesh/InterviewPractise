package in.com.example.numbers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Duplicates {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(11,11,12,12,13,12,13,14,15,16,17,18,19,20);
		Set<Integer> set = new HashSet<>(list);
		System.out.println(set);
	
	}

}
