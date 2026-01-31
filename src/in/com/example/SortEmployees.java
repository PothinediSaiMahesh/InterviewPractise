package in.com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortEmployees {

	public static void main(String[] args) {
		
	 List<Employee> list = Arrays.asList(
			 new Employee(1,"sai",300.0),
			 new Employee(2,"mahesh",6300.0),
			 new Employee(3,"pothinedi",8300.0),
			 new Employee(4,"mouni",1300.0)
			 
			 );
	    list.sort(Comparator.comparingDouble(emp -> emp.salary));
	    System.out.println(list);

	}

}
