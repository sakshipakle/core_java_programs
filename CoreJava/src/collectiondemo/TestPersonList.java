package collectiondemo;

import java.util.ArrayList;
import java.util.Iterator;
// how we able to save  class as object in list ----> using constructor, iterator
class PersonInfo
{
	int id;
	String name;
	int age;
	String city;
	
	public PersonInfo(int id, String name, int age, String city) 
	{
		this.id = id;
		this.name = name;
		this.age = age;
		this.city = city;
	}
}

public class TestPersonList {

	public static void main(String[] args) {
		PersonInfo p1 = new PersonInfo(101, "Sakshi", 23, "Pune");
		PersonInfo p2 = new PersonInfo(102, "Sakhi", 21, "Mumbai");
		PersonInfo p3 = new PersonInfo(103, "priya", 20, "Nagpur");
		PersonInfo p4 = new PersonInfo(104, "Riya", 29, "Dharashiv");
		
		ArrayList<PersonInfo> a1 = new ArrayList<PersonInfo>();
		a1.add(p1);
		a1.add(p2);
		a1.add(p3);
		a1.add(p4);
		
		Iterator itr = a1.iterator();
		while(itr.hasNext())
		{
			PersonInfo p = (PersonInfo)itr.next();
			System.out.println("person id : "+p.id +" "+"Person name : "+p.name  +" "+"Person age : "+p.age +" "+"Parson city : "+p.city);
		}
	}

}
