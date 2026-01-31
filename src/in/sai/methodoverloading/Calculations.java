package in.sai.methodoverloading;
//MethodOverLoading Example
public class Calculations {
	
	public void add(int a,int b) {
		
		System.out.println(a+b);
		
	}
	
	public void add(int a,int b,int c) {
	System.out.println(a+b+c);
	}
	
	public void add(String a,String b) {
		System.out.println(a+b);
	}
	
	public void add(double a,double b,double c,double d) {
		System.out.println(a+b+c+d);
		
	}
	  public static void main(String[] args) {
		Calculations cal = new Calculations();
		
		cal.add(12, 15);
		cal.add(12, 13, 45);
		cal.add("a", "b");
		cal.add(1.8, 7.8,8.9, 98.0);
	}

}
