package in.sai.abstrac.example.mathUtils;

public class MathUtils {

	public static int add(int a,int b) {
		return a+b;
	}
	
	public static int square(int n) {
		return n*n;
	}
	
	public static void main(String[] args) {
		
		System.out.println(MathUtils.add(1, 2));
		System.out.println(MathUtils.square(7));
	}
}
