package in.sai.inheritance;

public class PartTimeEmployee  extends Employee{
	
	int hoursWorked;
	
	int hourlyRate;
	public void setHoursWorked(int hoursWorked) {
	  this.hoursWorked = hoursWorked;
		}	
	public void sethourlyRate(int hourlyRate) {
		 this.hourlyRate = hourlyRate;
	}
	
	@Override
	public double calculateSalary() {
		return hoursWorked*hourlyRate;
		
	}

}
