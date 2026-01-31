package in.example.employee;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparableDemo {

	public static void main(String[] args) {
		
	List<Employee> list = Arrays.asList(
		new Employee(101,"sai",70000.0),
		new Employee(102,"mahesh",77000.0),
		new Employee(103,"manoj",79000.0),
		new Employee(104,"naidusai",6000.0));
	
	    
	 Collections.sort(list, new Employee(1, "sai", 1100.0));
	 System.out.println(list);
			

	}

}
