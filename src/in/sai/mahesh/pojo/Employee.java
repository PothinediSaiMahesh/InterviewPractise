package in.sai.mahesh.pojo;

public class Employee {
	
	private int id;
	public String name;
	protected double salary;
	
	
	
	public Employee() {
		System.out.println("No Args Constructor");
	}
	
	public Employee(int id,String name,double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public void setId(int id) {
		this.id = id;
		
	}
    public int getId() {
    	return id;
    }
     public String toString() {
    	 return "Employee[id  :"+id+"name  :"+name+"salary   :"+salary+"]";
     }
}
