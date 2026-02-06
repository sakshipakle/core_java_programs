package collectiondemo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class MapDemo {

	public static void main(String[] args) 
	{

		// HashMap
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
		
		//LinkedHashMap
		
        LinkedHashMap m2 = new LinkedHashMap();
		
		m2.put(1, "Ram");
		m2.put(2, "Krishna");
		m2.put(3, "Hari");
		m2.put(4, "Mahadev");
		
		System.out.println("Linked Hash map: "+m2);
		
		Set s2 = m2.entrySet();
		
		Iterator itr = s2.iterator();
		while(itr.hasNext())
		{
			Map.Entry entry = (Map.Entry)itr.next();
			System.out.println(entry.getKey() +" "+entry.getValue());
		}
		
		
		//TreeMap
		
		  TreeMap m3 = new TreeMap();
			
			m3.put(1, "Ram");
			m3.put(2, "Krishna");
			m3.put(3, "Hari");
			m3.put(4, "Mahadev");
			
			System.out.println("Tree map: "+m3);
			
			Set s3 = m3.entrySet();
			
			Iterator ite = s3.iterator();
			while(ite.hasNext())
			{
				Map.Entry entry = (Map.Entry)ite.next();
				System.out.println(entry.getKey() +" "+entry.getValue());
			}
		

    }
} 
