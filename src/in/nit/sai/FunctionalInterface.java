package in.nit.sai;

public class FunctionalInterface implements Calculate {
	
	public static void main(String[] args) {
		
		Calculate c1 = ( a, b) -> a+b;
		Calculate c2 = (a,b) -> a*b;
		Calculate c3 = (a,b) -> a-b;
		Calculate c4 = (a,b) -> a*a;
		Calculate c5 = (a,b) -> b*b;
		
		System.out.println(c1.operate(12, 34));
		System.out.println(c2.operate(45, 80));
		System.out.println(c3.operate(45, 80));
		System.out.println(c4.operate(45, 80));
		System.out.println(c5.operate(45, 80));
		
		
		

			
			}

	@Override
	public int operate(int a, int b) {
		
		return 0;
		
		

	
	}
	
	    
	    
			
	
	}







interface Calculate{
	
	int operate(int a ,int b);
	
	default void start() {
		System.out.println("This is a default Method");
		
	}
	
}
