package in.sai.abstrac.example.overridng;

public class Main {

	public static void main(String[] args) {
		
		
		
		Employee emp1 = new PermanentEmployee();
		System.out.println(emp1.calculateBonus(50000.0));
		
		Employee emp2 = new ContractEmployee();
		System.out.println(emp2.calculateBonus(50000.0));

	}

}
