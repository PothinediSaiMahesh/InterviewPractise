package in.com.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByDept {

	public static void main(String[] args) {
		
		List<Employee> list = Arrays.asList(
				new Employee("A", "IT", 60000.0),
                new Employee("B", "HR", 50000.0),
                new Employee("C", "IT", 80000.0),
                new Employee("D", "Finance", 70000.0)
				
				);
		
		 Map<String, List<Employee>> byDept = list.stream()
	                .collect(Collectors.groupingBy(Employee::getDept));

	        byDept.forEach((dept, list1) -> {
	            System.out.println(dept + "   "+list1);
	                   
	    
	});
	}
}
