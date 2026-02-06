package collectiondemo;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		
		Vector<String> v1 = new Vector<String>();
		
		v1.add("Tiago");
		v1.add("Altroz");
		v1.add("Harrier");
		v1.add("punch");
		v1.add("Safari");
		
		System.out.println(v1);
		
		v1.addElement("Sierra");
		System.out.println("Adding element :"+v1);
		System.out.println("Retrieve first element: "+v1.firstElement());
		
		System.out.println("Retrieve last element: "+v1.lastElement());

		System.out.println("Random number: "+v1.elements());
		
		System.out.println("Retrive specific element: "+v1.elementAt(4));
		
		System.out.println("Remove element: "+v1.remove(2));
		System.out.println(v1);
		
		//System.out.println("Remove element: "+v1.removeElementAt(1));
		v1.removeElementAt(1);
		System.out.println(v1);
		
		System.out.println(v1.get(1));

		System.out.println(v1.size());

		v1.remove(2);	
	}
}
