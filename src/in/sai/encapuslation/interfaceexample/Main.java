package in.sai.encapuslation.interfaceexample;

public class Main {

	public static void main(String[] args) {
		
		Lenovo l = new Lenovo();
		l.name();
		l.brand();
		l.generation();
		l.price();
		System.out.println(l);
		
		HP hp = new HP();
		hp.name();
		hp.generation();
		hp.price();
		hp.brand();
		hp.hello();
		
		System.out.println(hp);

	}

}
