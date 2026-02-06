package collectiondemo;

import java.util.ArrayList;
import java.util.Iterator;

public class ListTest {

	public static void main(String[] args) 
	{
		ArrayList a1 = new ArrayList();
		
		a1.add(101);
		a1.add("Sakshi");
		a1.add("sakhi");
		a1.add("pune");
		a1.add(57.99);
		a1.add("pune");
		
		//a1.add(1, "Shyam");
		
		System.out.println("original array list : "+a1);
		
		a1.set(1, "john");
		
		System.out.println("After replace array list : "+a1);
		
		System.out.println("get name of index at 4 : "+a1.get(4));
		
 //===================================================================
		
      ArrayList a2 = new ArrayList();
		
		a2.add(101);
		a2.add("anaya");
		a2.add("raj");
		
		a1.addAll(a2);  //adding a data from another collection
		System.out.println("Add 2 Array List : "+a1);
		
		
		/*Iterator itr =a1.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}*/

	}

}
