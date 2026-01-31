package in.com.example.stream1;

import java.util.List;

public class StreamPractise {

	public static void main(String[] args) {
		
		List<Integer> list = List.of(20,18,16,14,2,14,16,18,20);
		
	
		
		int count1 = (int) list.stream()
		 .filter(t ->t%2==0)
		 .map(t ->{
			 
			 String s = "";
			 for(int i=0;i<=t;i++)
				 s += "*";
			 return s;
			 
			 
			 
			 
		 }
				 
				 
				 )
		  .peek(System.out::println)
		  .count();
		
		System.out.println(count1);


}
}

