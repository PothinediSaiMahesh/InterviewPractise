package in.sai.mahesh.thread;

public class MultiThreading{

	public static void main(String[] args) {
		
		Thread t1 = new Thread();
		Thread t2 = new Thread();
		Thread t3 = new Thread();
		Thread t4 = new Thread();
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
		System.out.println(Thread.activeCount());
		
		Employee emp = new Employee();
	    emp.start();
	    Manager man = new Manager();
	    man.start();
	    
	    System.out.println(Thread.activeCount());
	}

}

class Employee extends Thread {
	
	public void run() {
		System.out.println("Hello");
		
	}
	
}
class Manager extends Thread{
	public void run() {
		System.out.println("Hello Manager");
	}
}