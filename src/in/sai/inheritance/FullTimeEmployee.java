package in.sai.inheritance;

public class FullTimeEmployee extends Employee{
	
	int hra;
	double da;
	
	public void setHra(int hra) {
	    this.hra= hra;
	}
	
	public void setDa(double da) {
		 this.da = da;
	}
	
	public double calculateSalary() {
		return super.calculateSalary()+hra+da;
		
		
		
	}

	
}
