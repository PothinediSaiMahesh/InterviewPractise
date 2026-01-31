package in.sai.mahesh.pothineedi;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class QPractice {

	public static void main(String[] args) {
		
		Queue pq = new PriorityQueue(Comparator.reverseOrder());
		pq.offer(12);
		pq.add(23);
		pq.offer(32);
		pq.offer(45);
		pq.offer(56);
		
		System.out.println(pq);
		
		while(!pq.isEmpty()) {
			System.out.println(pq.poll());
		}
	    
		
		

	}

}
