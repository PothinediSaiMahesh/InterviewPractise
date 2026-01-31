package in.saimahesh.bank;

public class Student {

	public static void main(String[] args) {
		
		int marks = 35;
		if(marks < 35 ) {
			System.out.println("Student failed");
		}else if(marks == 35 ) {
			System.out.println("Student Passed");
		}else if( marks > 35 && marks <70) {
			System.out.println("Student got Third Class");
		}else if(marks > 70 && marks < 85) {
			System.out.println("Student got Second Class");
		}else if(marks > 85) {
			System.out.println("Student got First Class");
		}else {
			System.out.println("You need to preapre well");
		}

	}

}
