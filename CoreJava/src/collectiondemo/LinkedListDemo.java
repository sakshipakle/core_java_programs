package collectiondemo;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<String> l1 = new LinkedList<String>();
		l1.add("Sakshi");
		l1.add("Anaya");
		l1.add("Prathamesh");
		l1.add("Devansh");
		l1.add("Shreyansh");
		System.out.println("Print the list : "+l1);
		l1.addFirst("Rutwa");
		System.out.println("Add elementat first position : "+l1);

		l1.addLast("Rohan");
		System.out.println("Add elementat Last position : "+l1);
		
		l1.push("Asmita");
		System.out.println("push elementat first position : "+l1);
		
		l1.offer("Akansha");
		System.out.println("offer add elements : "+l1);
		
		l1.offerLast("Mayuri");
		System.out.println("element at last position : "+l1);
		
		System.out.println("At particular index : " + l1.get(1));
 
		System.out.println("First element : " + l1.getFirst());
		
        System.out.println("Last element  : " + l1.getLast());
		
        System.out.println(l1.peek());

        System.out.println(l1.peekFirst());

        System.out.println(l1.peekLast());

        System.out.println(l1.remove());

        System.out.println(l1.remove(4));
        
        System.out.println(l1.removeFirst());

        System.out.println(l1.removeLast());

        System.out.println(l1.pollFirst());

        System.out.println(l1.pollLast());


	}

}
