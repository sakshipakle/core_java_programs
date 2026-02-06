package collectiondemo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class MapMethods {

	public static void main(String[] args) {

	HashMap m1 = new HashMap();
				
	m1.put(1, "Ram");
	m1.put(2, "Krishna");
	m1.put(3, "Hari");
	m1.put(4, "Mahadev");
				
	System.out.println("Hash map: "+m1);
				
	Set s = m1.entrySet();
				
	Iterator it = s.iterator();
	while(it.hasNext())
	  {
		Map.Entry entry = (Map.Entry)it.next();
		System.out.println(entry.getKey() +" "+entry.getValue());
	  }
	m1.remove(3);
	System.out.println("After removing hash map: "+m1);
	
	System.out.println("Return keys from hash map: "+m1.keySet());
	
	System.out.println("retuens true or false Hash map: "+m1.containsKey(3));
	
	System.out.println("retuens value Hash map: "+m1.containsValue("Ram"));
	
	System.out.println("get value of 2nd key Hash map: "+m1.get(2));
	
	m1.replace(4, "Bholenath");
	System.out.println("After replacing  Hash map: "+m1.containsKey(3));
				
	}

}
