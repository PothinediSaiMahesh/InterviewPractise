package in.nit.sai;

import java.util.Arrays;
import java.util.List;

public class ParallelStream {

	public static void main(String[] args) {
		
		List<Integer> numbers =Arrays.asList(1,4,356,43,23,34,57,89,90);
		numbers.parallelStream()
		.forEach(n -> System.out.println(Thread.currentThread().getName()+":"+n));
	}

}
