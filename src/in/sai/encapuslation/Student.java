package in.sai.encapuslation;

public class Student {
	
	private int rollNo;
	private String name;
	private boolean isAttended;
	
	public Student(int rollNo) {
		this.rollNo = rollNo;
		
	}
	 
	public void setStudentAttendence(boolean flag) {
		if(!isAttended)
		isAttended = flag;
		System.out.println("Teacher assigned attendence   "+isAttended);
		
	}
	
	public boolean getStudentAttendence() {
		System.out.println("Teacher Accessed student attendence");
		return isAttended;
		
	}
//	public int getRollNo() {
//		return rollNo;
//	}
//	public void setRollNo(int rollNo) {
//		this.rollNo = rollNo;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public boolean isAttended() {
//		return isAttended;
//	}
//	public void setAttended(boolean isAttended) {
//		this.isAttended = isAttended;
//	}
//	@Override
//	public String toString() {
//		return "Student [rollNo=" + rollNo + ", name=" + name + ", isAttended=" + isAttended + "]";
//	}
//	

}
