package collectiondemo;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		
		PriorityQueue<String> pq = new PriorityQueue<String>();
		
		pq.add("Banana");
		pq.add("Apple");
		pq.add("Grapes");
		pq.add("Guva");
		pq.offer("Orange");
		System.out.println("Print queue : "+pq);
		
		System.out.println("Print head of queue : "+pq.peek());
		
		System.out.println("Print head of queue : "+pq.element());
		
		pq.poll();
		System.out.println("After deleting print queue : "+pq);
		
		pq.remove();
		System.out.println("After removing print queue : "+pq);
		
	}

}
