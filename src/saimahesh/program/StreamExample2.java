package saimahesh.program;

import java.util.Arrays;
import java.util.List;

public class StreamExample2 {

	public static void main(String[] args) {
		
      //IntStream.of(5,7,8,9,90,98,76,65,54,43).forEach(System.out::println);
      //  IntStream.rangeClosed(10, 100).filter(n ->n%2==0).forEach(System.out::println);
    //IntStream.iterate(0, n -> n+2).limit(10).forEach(System.out::println);
		
	
		//IntStream.iterate(0, value -> value<=100, n->n+5).limit(10).skip(2).forEach(System.out::println);
    
		List<Integer> list = Arrays.asList(1,1,3,4,5,6,7,88,56,88);
	    Object[] arr = list.stream().distinct().toArray();
	    System.out.println(Arrays.toString(arr));

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	}
