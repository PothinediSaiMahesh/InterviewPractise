package saimahesh.program.encapusulation;

public class Saimahesh {

	public static void main(String[] args) {
		Human obj1 = new Human();
		obj1.setAge(20);
		obj1.setMarks(89.0);
		obj1.setName("saimahesh");
		Human obj2 = new Human();
		obj2.setAge(25);
		obj2.setMarks(92.0);
		obj2.setName("saimahesh pothineedi");
		
		System.out.println(obj1.getName()+"   "+obj1.getAge()+"   "+obj1.getMarks());
		System.out.println(obj2.getName()+"  "+obj2.getAge()+"   "+obj2.getMarks());
	}
	 

	
}
