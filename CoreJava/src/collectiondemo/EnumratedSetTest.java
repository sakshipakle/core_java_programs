package collectiondemo;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

enum colors{Green, Saffron, Blue, Red, Yellow}
enum days{Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday}
enum City{Pune, Mumbai, Nagpur, Kolhapur,}
public class EnumratedSetTest {

	public static void main(String[] args) {
		Set<colors> s1 = EnumSet.allOf(colors.class);
		System.out.println("Name of colors: "+s1);
		
		Set<days> s2 = EnumSet.of(days.Monday, days.Friday, days.Tuesday);
		System.out.println("Name of days: "+s2);
		
		Set<days> s3 = EnumSet.noneOf(days.class);
		System.out.println("Name of days: "+s3);
		
		List<City> l1 = List.of(City.Pune, City.Nagpur );
		Set<City> s4 = EnumSet.copyOf(l1);
		System.out.println("Name of Cities: "+s4);
	}

}
