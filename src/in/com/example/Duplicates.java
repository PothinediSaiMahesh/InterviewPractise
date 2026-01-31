package in.com.example;

import java.util.HashSet;
import java.util.Set;

public class Duplicates {

	public static void main(String[] args) {
		
		int[] arr = {1,2,2,3,4,5,6,7,8};
		
		Set<Integer> seen = new HashSet<>();
		Set<Integer> duplicates = new HashSet<>();
		for(int num : arr) {
			if(!seen.add(num)) {
				duplicates.add(num);
			}
		}
		  System.out.println(duplicates);
	}
}