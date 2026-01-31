package in.sai.mahesh.multithreading;

public class Switch {

	public static void main(String[] args) {
		
		int number = -10;
		
		switch(Integer.compare(number, 0)) {
		case -1:
			System.out.println("It is negitive Number");
		     break;
		case 0:
			System.out.println("It is a Zero");
			break;
		case 1:
			System.out.println("It is a Positive Number");
			break;
		}
		

	}

}
