package in.sai.encapuslation.student;

public class Student {
	
	private int studentId;
	
	private String name;
	
	private double totalFee;
	
	private double paidFee;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		if(studentId>0) {
		this.studentId = studentId;
	}else {
		System.out.println("Student Id must be greater than the 0");
	}
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		if(name!=null &&  !name.isEmpty()) {
			
		this.name = name;
	}else {
		System.out.println("Name Cannot be empty");
	}
}


	public double getTotalFee() {
		
		return totalFee;
	}

	public void setTotalFee(double totalFee) {
		if(totalFee > 0) {
		this.totalFee = totalFee;
	}else {
		System.out.println("Total fee must be greater than the 0");
	}
	
	}
	public double getPaidFee() {
		return paidFee;
	}

	public void setPaidFee(double amount) {
		if(amount > 0) {
			if(paidFee + amount <= totalFee ) {
				paidFee = paidFee + amount;
			}else {
				System.out.println("Payment Exceeds total Fee");
			}
				
			}else {
				System.out.println("Payment amount must be greater than 0");
		}
		this.paidFee = paidFee;
	}
	 public double getDueFee() {
		 return totalFee - paidFee;
	 }

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + ", totalFee=" + totalFee + ", paidFee=" + paidFee
				+ "]";
	}
	public void displayStudntDetails() {
		System.out.println("Student ID"+studentId);
		System.out.println("Student name"+name);
		System.out.println("Student TotalFee"+ totalFee);
		System.out.println("Student Paid Fee"+paidFee);
		System.out.println("Stuedent Due Fee"+getDueFee());
	}
	

}
