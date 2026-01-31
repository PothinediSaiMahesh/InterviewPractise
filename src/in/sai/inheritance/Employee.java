package in.sai.inheritance;

public class Employee {
	
	int empId;
	String name;
	protected double basicSalary;
	
	public void setEmpId(int empId) {
		this.empId= empId;
	}
	
	public void setName(String name) {
		this.name = name;
		
	}
	
	public void setBasicSalary(double basicSalary) {
		this.basicSalary= basicSalary;
	}	

	public void displayDetails() {
		System.out.println("EmployeeId"+empId);
		System.out.println("Name"+name);
		
	}
	
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", name=" + name + ", basicSalary=" + basicSalary + "]";
	}

	public double calculateSalary() {
		return basicSalary;
	}

}
