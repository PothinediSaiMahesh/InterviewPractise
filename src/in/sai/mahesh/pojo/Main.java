package in.sai.mahesh.pojo;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {

    Employee e1 = new Employee();
    e1.setId(101);
    e1.name = "Pothineedi Sai Mahesh";
    e1.salary = 89898.0;
    
    
    Employee e2 = new Employee();
    e2.setId(102);
    e2.name = " Sai Mahesh";
    e2.salary = 189898.0;
    
    
    Employee e3 = new Employee();
    e3.setId(103);
    e3.name = "Pothineedi";
    e3.salary = 289898.0;

    
    Employee[] employees = new Employee[] {e1,e2,e3};
    for(Employee emp: employees) {
    	System.out.println(emp);
    }
	}

}
