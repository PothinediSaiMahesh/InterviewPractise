package OOPsConcepts;

public class Person {

	public static String helloSai() {
		return"I am Sai Mahesh Pothinnedi from Agarthipalem";
		
	}
	private String name;
	
	private int age;
	
	public Person(String name,int age) {
		this.name=name;
		this.age = age;
	}
//	public Person() {
//		this.name= name;
//		this.age= age;
		
//}
	
	public String sayHello() {
		return "Hello I'M"+name+"from agarthipalem,My Age is"+age;
	}
	
	
	
	
	public String troString() {
		return "Name"+name+"age"+age;
		
		
	}
	
	public void setName(String name) {
		this.name = name;
		
	}
	
	public String getName() {
		return name;
	}
	
	public void setAge(int Age) {
		
		this.age= age;

		
	}
	
}
