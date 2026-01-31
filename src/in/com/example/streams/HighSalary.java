package in.com.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class HighSalary {

	public static void main(String[] args) {
		List<Employee> list = Arrays.asList(
				new Employee("Z",9000.0),
				new Employee("A", 40000.0),
                new Employee("B", 60000.0),
                new Employee("C", 80000.0),
                new Employee("D",9000.0)
      );
		
	List<Employee> high  = list.stream()
			.filter(e -> e.getSalary()>50000)
			.collect(Collectors.toList());
	high.forEach(e ->System.out.println(e.getName()+"  "+e.getSalary()));
				
		

	
			
				
				

	}

}
