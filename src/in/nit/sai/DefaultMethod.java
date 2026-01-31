package in.nit.sai;

public class DefaultMethod {

	public static void main(String[] args) {
		
		 Vehicle v = new Vehicle();
		 v.hello();
		
		}
		
	}



class Vehicle implements Bike{
	
}


interface Bike{
	
	default  void hello() {
		System.out.println("Hello this is Default Method Example");
		
	}
}