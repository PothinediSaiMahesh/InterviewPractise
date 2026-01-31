package saimahesh.program;

public class sumoftheevennumbers {

	public static void main(String[] args) {
		int num =40;
		int sum=0;
		while(num<=80) {
			if(num%2==0) {
				System.out.println(sum);
				sum+=num;
			}
			num++;
		}

	}

}
