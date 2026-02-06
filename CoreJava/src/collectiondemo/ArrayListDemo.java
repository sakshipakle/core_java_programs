package collectiondemo;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {

	public static void main(String[] args) 
	{
		ArrayList a3 = new ArrayList();
		
		a3.add(10);
		a3.add(45);
		a3.add(96);
		a3.add(20);
		a3.add(67);
		
		System.out.println("Original Array : "+a3);
		Collections.sort(a3);
		System.out.println("Ascending Sorted Array list : "+a3);
		
		Collections.sort(a3, Collections.reverseOrder() );
		System.out.println("desending Sorted Array list : "+a3);
		
		//=======================================================================
		
		ArrayList a4 = new ArrayList();
        
		a4.add("Sakshi");
		a4.add("Prathamesh");
		a4.add("Anaya");
		a4.add("Sarwam");
		a4.add("Devansh");
		
		System.out.println("Original Array : "+a4);
		Collections.sort(a4);
		System.out.println("Ascending Sorted Array list : "+a4);
		
		Collections.sort(a4, Collections.reverseOrder() );
		System.out.println("desending Sorted Array list : "+a4);
		
		a4.remove(2);
		System.out.println("After removing array list : "+a4);
		
		a4.remove("Sakshi");
		System.out.println("After removing array list : "+a4);
		
		a4.addAll(a3);
		System.out.println("Add all array list : "+a4);
		
		a4.removeAll(a3);
		System.out.println("Remove all array list : "+a4);
		

		
	}

}
