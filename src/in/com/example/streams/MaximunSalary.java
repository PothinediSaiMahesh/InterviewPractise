package in.com.example.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MaximunSalary {
	public static void main(String[] args) {
		List<Employee> list = Arrays.asList(
				new Employee("Z",900000.0),
				new Employee("A", 40000.0),
                new Employee("B", 60000.0),
                new Employee("C", 80000.0),
                new Employee("D",9000.0));
		
	Employee result = list.stream()
			   .max(Comparator.comparing(Employee::getSalary))
			   .get();
	
	System.out.println("Maximun Salary"+result.getName());
			
		
		

	}

}
