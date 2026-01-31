package in.sai.mahesh.pojo;

import java.io.Serializable;

public class Student implements Serializable {
	
	private int id;
	
	private String name;
	
	private double marks;
	
	private void setId(int id) {
		this.id = id;
		
		
	}
	
	private void setName(String name) {
		this.name = name;
	}
	
	private void setMarks(double marks) {
		this.marks = marks;
	}
	
	public String  toString() {
		return "Student [ id"+id+"name"+name+"marks"+marks+"]";
	}
	
	public int getId() {
		return id;
		
	}
	
	public String getName() {
		return name;
		
	}
	
	public double getMarks() {
		return marks;
	}
	
	 

}
