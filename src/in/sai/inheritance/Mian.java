package in.sai.inheritance;

public class Mian {

	public static void main(String[] args) {
		
		
		FullTimeEmployee femployee = new FullTimeEmployee();
	    femployee.setEmpId(101);
		femployee.setName("Sai Mahesh Pothineedi");
		femployee.setBasicSalary(300000.0);
		femployee.setDa(10000);
		femployee.setHra(5000);
		
		femployee.displayDetails();
		System.out.println(femployee.calculateSalary());
		System.out.println("-----------------------------------------------------------");
		PartTimeEmployee pt = new PartTimeEmployee();
		pt.setEmpId(102);
		pt.setName("   Mahesh");
		pt.sethourlyRate(500);
		pt.setHoursWorked(40);
		
		pt.displayDetails();
		System.out.println("ParttimeEmployeeSalary"+pt.calculateSalary());
	}

}
