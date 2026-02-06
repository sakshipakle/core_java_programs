package collectiondemo;

import java.util.EnumMap;

enum colors1{Green, Saffron, Blue, Red, Yellow}

public class EnumeratedMapTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// EnumMap --> class
		
		EnumMap<colors1, String> map = new EnumMap<colors1, String>(colors1.class);

		map.put(colors1.Green, "1");
		map.put(colors1.Saffron, "2");
		map.put(colors1.Yellow, "3");
		
		System.out.println(map);
	}

}
