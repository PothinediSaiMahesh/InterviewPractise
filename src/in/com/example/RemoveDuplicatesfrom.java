package in.com.example;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesfrom {

	public static void main(String[] args) {
		
		int[] arr = {1,2,2,3,4,5,5,6,7,8};
		
		Set<Integer> set = new HashSet<>();
		
		
		for(int num : arr) {
			set.add(num);
		}
		 System.out.println(set);

	}

}
