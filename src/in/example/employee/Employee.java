package in.example.employee;

import java.util.Comparator;

public class Employee implements Comparator<Employee> {
	
	private int id;
	
	private String name;
	
	private Double salary;
	
	public Employee(int id,String name,double salary) {
		this.id= id;
		this.name = name;
		this.salary = salary;
		
	}

	   public double getSalary() {
		   return salary;
		   
	   }
	
	
	public String toString() {
		return name+"  "+salary;
		
	}

	@Override
	public int compare(Employee e1, Employee e2) {
		// TODO Auto-generated method stub
		return Double.compare(e1.salary, e2.salary);
	}
	
	

}
