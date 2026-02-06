package collectiondemo;

import java.util.TreeSet;

public class DemoTreeSet {

	public static void main(String[] args) {
		
		TreeSet<Integer> t1 = new TreeSet<Integer>();
		t1.add(27);
		t1.add(26);
		t1.add(21);
		t1.add(16);
		t1.add(19);
		t1.add(18);
		t1.add(17);
		
		System.out.println(t1);
		
		t1.pollFirst();
		System.out.println("poll first: "+t1);
		
		t1.pollLast();
		System.out.println("poll Last: "+t1);
		
		//System.out.println("Descending set: "+t1.descendingSet());
		
		System.out.println("head set:"+t1.headSet(19, true));
		System.out.println("tail set:"+t1.tailSet(19, false));
		System.out.println("sub set: "+t1.subSet(18, true, 26, true ));
		System.out.println("Higher of 11: "+t1.higher(11));
		System.out.println("Lower of 20: "+t1.lower(20));
		System.out.println("ceiling of 25 :"+t1.ceiling(25));
		System.out.println("floor of 20 :"+t1.floor(20));

	}

}
