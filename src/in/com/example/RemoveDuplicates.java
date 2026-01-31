package in.com.example;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,1,2,3,3,4,4,4,5,6);
		Set<Integer> set = new LinkedHashSet<>(list);
		System.out.println(set);
	}

}
