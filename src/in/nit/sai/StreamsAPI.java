package in.nit.sai;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsAPI {

	public static void main(String[] args) {
		
     List<String> list = Arrays.asList("sai","swaroop","krishna","mouni","suresh","mahesh");
		
     list.stream()
     .filter(n -> n.endsWith("sh"))
     .map(String :: toUpperCase)
     .forEach(System.out::println);
     
      list.stream()
     .filter(n->n.startsWith("k"))
     .map(String :: toUpperCase)
     .forEach(System.out::println);
     
	}
	   

}
