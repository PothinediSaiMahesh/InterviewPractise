package in.sai.abstrac.example.bean;

import java.io.Serializable;

public class Student  implements Serializable{
	
	private int id;
	private String name;
	private double marks;
	
	public Student() {
		
	}
	
	public Student(int id,String name,double salary) {
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	public String toString() {
		return "Student[id"+id+"Name"+name+"marks"+marks+"]";
	}

}
