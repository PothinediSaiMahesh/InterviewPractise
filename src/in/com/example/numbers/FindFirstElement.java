package in.com.example.numbers;

import java.util.Arrays;
import java.util.List;

public class FindFirstElement {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,22,11,23,45);
		
		int num = list.stream()
				.filter(n -> n>10)
				.findFirst()
				.orElse(-1);
		
		System.out.println("FirstEelement   "+ num);
	}

}
