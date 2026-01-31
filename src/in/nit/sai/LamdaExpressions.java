package in.nit.sai;

public class LamdaExpressions {

	public static void main(String[] args) {
		
	Car c1  = speed ->
	{
		System.out.println("Hello this is car c1");
		System.out.println("Helo this is car c1 subtype");
		System.out.println("Hello this is car c1 super type");
	};
	Car c2  = (int speed) -> System.out.println("Hello this is car c2"+speed);	
	Car c3  = (int speed) -> System.out.println("Hello this is car c3"+speed);
	c1.drive(20);
	c2.drive(30);
    c3.drive(40);
    Audi a = new Audi();
    a.drive(60);
	}
	
		
	

	}






class Audi implements Car{

	@Override
	public void drive(int speed) {
		System.out.println("Hello this is Audi Car");
		
	}
	
}




 
interface Car{
	void drive(int speed);
}
