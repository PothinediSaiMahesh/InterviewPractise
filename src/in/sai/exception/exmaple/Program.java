package in.sai.exception.exmaple;

public class Program {

	public static void main(String[] args) {
		
		
		int fnumber = 8;
		int snumber = 0;
		
		int result = 0;
		try {
		result = fnumber/snumber;
		}catch(ArithmeticException ae){
			System.out.println(ae.toString());
			throw ae;
			
		}finally {
			System.out.println("This is Finally Block");
		}
		
		System.out.println(result);
		
			
		}
	}


