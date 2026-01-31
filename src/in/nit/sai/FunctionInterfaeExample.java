package in.nit.sai;

public class FunctionInterfaeExample {

	public static void main(String[] args) {
		
		Calculator add = (a,b) -> a+b;
		Calculator multi = (a,b) -> a*b;
		
		System.out.println(add.operate(1, 2));
		System.out.println(multi.operate(3, 4));
			
	}

	
	


}



interface Calculator{
	
	int operate(int a,int b);
	
	
}
