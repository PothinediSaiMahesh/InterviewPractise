package in.nit.sai;

import java.util.Arrays;
import java.util.List;

public class MethodReference {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("sai","mahesh","pothineedi",
				"maha","lahari","mounika","manoj","manish"
				);
		
//		names.forEach(name -> System.out.println(name));
		names.forEach(System.out::println);
		
		
		

	}

}
