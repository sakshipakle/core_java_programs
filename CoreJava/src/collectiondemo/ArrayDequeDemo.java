package collectiondemo;

import java.util.ArrayDeque;

public class ArrayDequeDemo {

	public static void main(String[] args) {
		ArrayDeque<String> ad = new ArrayDeque<String>();
		
		ad.add("Sakshi");
		ad.add("Sakhi");
		ad.add("Sanika");
		ad.add("Vaishu");
		ad.add("Kanchan");
		
		ad.offer("Sneha");
		System.out.println("After addingArrayDeque: "+ad);

		ad.offerFirst("Priya");
		System.out.println("Adding head ArrayDeque: "+ad);
	
		ad.offerLast("Shweta");
		System.out.println("Adding last ArrayDeque: "+ad);
		
		ad.remove();
		System.out.println("After remove ArrayDeque: "+ad);
		
		ad.poll();
		System.out.println("After poll ArrayDeque: "+ad);
		
		ad.pollLast();
		System.out.println("After pollLast ArrayDeque: "+ad);
		
		ad.pollFirst();
		System.out.println("After pollFirst ArrayDeque: "+ad);
	}
	

}
