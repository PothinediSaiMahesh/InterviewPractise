package in.sai.encapuslation.interfaceexample;

public interface Laptop {
	
	public void name();
	
	public void model();
	
	public void brand();
	
	public void generation();
	
	public void price();
	
	default void hello() {
		System.out.println("Hello Weleome to the Laptop Store");
		
	}
	
	static void hello1() {
		System.out.println("Hello guys");
	}

}
