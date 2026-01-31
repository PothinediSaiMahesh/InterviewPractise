package in.sai.mahesh.multithreading;

public class MultiThreadingTest {

	public static void main(String[] args) throws Exception {
		BrickDairy bd = new BrickDairy();
		
		Runnable r1 = () -> {
			
			for(int i=0;i<-10000;i+=50) {
			bd.incrementbrickCount();
			}
		};
		
		Runnable r2 = () -> {
			for(int i=0;i<=5000;i++) {
				bd.incrementbrickCount();
			}
		};
		
		Runnable r3 = () -> {
			for(int i=0;i<=15000;i+=50) {
				bd.incrementbrickCount();
			}
		};
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		Thread t3 = new Thread(r3);
		
		t1.start();
		t2.start();
		t3.start();
		
		
		t1.join();
		t2.join();
		t3.join();
		System.out.println(bd.brickCount);

	}

}

class BrickDairy{
	
	int brickCount = 0;
	
	public void incrementbrickCount() {
		brickCount +=50;
	}
}
