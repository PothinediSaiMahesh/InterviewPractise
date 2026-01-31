package in.com.example.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HighestSalary {

	public static void main(String[] args) {
		
		List<Employee> list = Arrays.asList(
				new Employee("A", "IT", 120000.0),
                new Employee("B", "HR", 50000.0),
                new Employee("C", "IT", 80000.0),
                new Employee("D","HR", 70000.0),
                new Employee("F", "HR", 50000.0),
                new Employee("G", "Finance", 70000.0));
//		Map<String,Employee> highsalary = 	list.stream()
//      .collect(Collectors.groupingBy(Employee::getDept,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)), Optional::get)));
//		
//		highsalary.forEach((dept,emp) ->
//		  System.out.println(emp.getSalary()));
//		
//		
//		
//		List<Employee> list1 = list.stream()
//	    .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
//	    .collect(Collectors.toList());
//		
//		list1.forEach(e -> System.out.println(e.getName()+"  "+e.getSalary()));
//	  
//		System.out.println("--------------------------------------------------------------");
//		
//		Map<String,Employee> minSalary = list.stream()
//.collect(Collectors.groupingBy(Employee::getDept,Collectors.collectingAndThen(Collectors.minBy(Comparator.comparingDouble(Employee::getSalary)), Optional::get)));
//		
//    minSalary.forEach((dept,emp)->
//    
//       System.out.println(emp.getName()+" "+emp.getDept()+" "+emp.getSalary()));
//    System.out.println("--------------------------------------------------------------");
//		
//    List<Employee> ascending =  list.stream()
//     .sorted(Comparator.comparingDouble(Employee::getSalary))
//     .collect(Collectors.toList());
//    
//    ascending.forEach(e -> System.out.println(e.getName()+"  "+e.getSalary()));
//   
//    System.out.println("--------------------------------------------------------------");
//    Map<Integer,String>  counting = new HashMap<>();
//    counting.put(1, "apple");
//    counting.put(2, "orange");
//    counting.put(3, "apple");
//    counting.put(4, "banana");
//    counting.put(5, "banana");
//    counting.put(6, "apple");
//    counting.put(7, "watermelon");
//     Map<String,Long> count =   counting.values().stream()
//         .collect(Collectors.groupingBy(e -> e,Collectors.counting()));
//         
//       System.out.println(count);
//       
//       
//       System.out.println("Increase Salary 500");
//       
//        list.stream()
//       .map(emp -> { emp.setSalary(emp.getSalary()+500);
//       return emp;
//       })
//       .forEach(System.out::println);
//			
//	}
//
//}
		Map<String,Employee> minSalary = list.stream()
				.collect(Collectors.groupingBy(Employee::getDept,Collectors.collectingAndThen(Collectors.minBy(Comparator.comparingDouble(Employee::getSalary)), Optional::get)));
						
				    minSalary.forEach((dept,emp)->
				    
				       System.out.println(emp.getName()/*+" "+emp.getDept()+" "+emp.getSalary()*/));
				    System.out.println("--------------------------------------------------------------");
	}
}
