package in.sai.abstrac.example.pojo;

public class Main {

	public static void main(String[] args) {
		
		Employee emp1 = new Employee();
		emp1.setId(101);
		emp1.name = "saimahesh pothineedi";
		emp1.salary = 55555.5;

       Employee emp2 = new Employee();
		emp2.setId(102);
		emp2.name = " pothineedi";
		emp2.salary = 545555.5;
		
		
		
       Employee emp3= new Employee();
		emp3.setId(103);
		emp3.name = "saimahesh ";
		emp3.salary = 955555.5;
		
		Employee emp4= new Employee();
		emp4.setId(104);
		emp4.name = "Sai";
		emp4.salary = 6955555.5;
		
		Employee[] employees = new Employee[]{emp1,emp2,emp3,emp4};
		
		for(Employee emp :employees) {
			System.out.println(emp);
		}
		
	}

	}


