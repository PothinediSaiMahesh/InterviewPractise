package in.sai.abstrac.example.emp;

public class Employeesalary {
	
	
//	double basicSalary;
//	double bonus;
//	double tax;
//	
	
	
	public double calaculateSalary(double basicSalary) {
		return basicSalary+2000;
	}
	
	public double calaculateSalary(double basicSalary, double bonus) {
		return basicSalary + bonus;
		
		
	}
	
	public double calaculateSalary(double basicSalary, double bonus, double tax) {
		return (basicSalary + bonus) - tax;
	}
	
	public static void main(String[] args) {
		
		Employeesalary emp   = new Employeesalary();
		System.out.println(emp.calaculateSalary(12000.0));
		System.out.println(emp.calaculateSalary(12000.0, 5000));
		System.out.println(emp.calaculateSalary(12000.0, 5000, 1000));
		
	}

}
