package in.sai.mahesh.garbage;

public class GCPractice {
	
	public void finalize() {
		System.out.println("Finalise method is called");
	}

	public static void main(String[] args) {
		
		GCPractice gcp1 = new GCPractice();
		GCPractice gcp2 = new GCPractice();
		GCPractice gcp3 = new GCPractice();
		
		gcp1 = null;
		gcp2 = gcp3;
		
		new GCPractice();
		
		
        System.gc();
	}

}
