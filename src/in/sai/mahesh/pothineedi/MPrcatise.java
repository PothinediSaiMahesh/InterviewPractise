package in.sai.mahesh.pothineedi;

import java.util.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MPrcatise {

	public static void main(String[] args) {
		
		
		Map<Integer,String>  map = new HashMap<>();
		map.put(101, "saimahesh pothineedi");
		map.put(102, "mahesh");
		map.put(103, "sai");
		map.put(104, "pothineedi");
		map.put(105, "saimahesh");
		
		
		Set<Integer> keys =  map.keySet();
		for(Integer key : keys) {
			System.out.println(key);
		}
	
		
		Collection<String> values = map.values();
		
		for(String value : values) {
			System.out.println(value);
		}
		System.out.println("------------------------------");
		System.out.println(map.get(103));
		System.out.println(map.get(102));
		
		
		
		
	}

}
