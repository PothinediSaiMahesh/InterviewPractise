package in.com.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ConvertListtoMap {

	public static void main(String[] args) {
		List<Employee> emps = Arrays.asList(
                new Employee("A", 40000.0),
                new Employee("B", 60000.0),
                new Employee("C", 80000.0));
		
		Map<String,Double> map = emps.stream()
		.collect(Collectors.toMap(Employee::getName, Employee::getSalary));
		
		System.out.println(map);

	}

}
