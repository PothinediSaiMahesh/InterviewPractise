package in.nit.sai;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class MaximunValue {

	public static void main(String[] args) {
		
		
		List<Integer> list = Arrays.asList(12,14,25,23,21,17,15);
		
		int list1 = list.stream()
		.max(Integer::compare)
		.get();
		System.out.println(list1);
		
		int list2 = list.stream()
				.min(Integer::compare)
				.get();
		System.out.println(list2);
		
		
		List<Integer> list3 = list.stream()
				.filter(n->n%2==0)
				.collect(Collectors.toList());
		
		List<Integer> list4 = list.stream()
				.filter(n->n%2!=0)
				.collect(Collectors.toList());
	
		
		List<Integer> list5 = new ArrayList<>();
				list5.addAll(list3);
				list5.addAll(list4);
				
			        
		
		String string = "SaiMaheshPothineedi sai  mahesh pothineedi  ";	
		       
		  Optional<String>   longest =   Arrays.stream(string.split(" "))
		       .max(Comparator.comparingInt(String::length));
		       
		       
				
		System.out.println(list5);
		System.out.println(longest);
		
		List<Integer> list7 = Arrays.asList(12,14,25,23,21,17,15);
		List<Integer> list8 = Arrays.asList(12,14,25,21,34,32);
		
		
		List<Integer> list9 = new ArrayList<>();
		list9.addAll(list7);
		list9.addAll(list8);
		
		List<Integer> list10 = list9.stream()
		.collect(Collectors.groupingBy(e -> e,Collectors.counting())).entrySet()
		.stream().filter(e -> e.getValue()>1).map(e->e.getKey()).toList();
		
		System.out.println(list10);
		
		List<Integer> list11 = Arrays.asList(12,12,25,14,25,23,21,17,15);
		Set<Integer> list12 = new HashSet<>();
		List<Integer> list13 = list11.stream()
		.filter(e->!list12.add(e))
		.toList();
		
		System.out.println(list13);
		
		Set<Character> set = new LinkedHashSet<>();
		String s = "hSaiMhesah";
	     Optional<Character> str = s.chars()
	           .mapToObj(e ->(char)e)
	           .filter(e->!set.add(e))
	           .findFirst();
	           
	       int sum =   list11.stream()
	         .mapToInt(i->i)
	         .sum();
	         
	         
	           System.out.println(sum);
	           System.out.println(str);
	           
	           
	       int second = list11.stream()
	           .distinct()
	           .sorted(Comparator.reverseOrder())
	           .skip(1)
	           .findFirst()
	           .get();
	       System.out.println(second);   
	          
	       List<Integer> list14 = Arrays.asList(12,12,25,14,25,23,21,17,15);
		   List<String> list15 =    list14.stream()
		    .map( e ->String.valueOf(e))
		    .filter(e -> e.startsWith("1"))
		    .toList();
		    
		    System.out.println(list15);
	}

}
