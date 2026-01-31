package in.sai.mahesh.pothineedi;

public class ClassA {

	public static void main(String[] args) {
		
		Car c1 = new Car() {
			public void drive() {
				
				System.out.println("This is c1 drive");
				
			}
		};
		
		Car c2 = new Car() {
			public void drive() {
			    
			    int speed = 120;
				System.out.println("This is c2 drive");
			    System.out.println("This is c2 in portion 1");
			    if(speed>100)
			    	System.out.println("Rsh Driving");
			    else
			    	System.out.println("Normal driving");
			}
		};
		c2.drive();
		c1.drive();;
		Audi audi = new Audi();
		audi.drive();

	}

}

class Audi implements Car{

	@Override
	public void drive() {
		
		System.out.println("This is Audi Car drive Method");
		
	}
	
}

interface Car{
	void drive();
	
}
