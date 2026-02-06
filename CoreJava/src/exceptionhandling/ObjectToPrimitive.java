package exceptionhandling;

public class ObjectToPrimitive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("object to primitive types in wrapper class :-");
		Byte b=10;
		byte obj=b.byteValue();
		System.out.println("Byte value of:"+obj);
		Short s=20;
		short obj1=s.shortValue();
		System.out.println("Short value of:"+obj1);
		Integer i=30;
		int obj2=i.intValue();
		System.out.println("Int value of:"+obj2);
		Long l=5000L;
		long obj3=l.longValue();
		System.out.println("long value of:"+obj3);
		Float f=60.0f;
		float obj4=f.floatValue();
		System.out.println("float value of:"+obj4);
		Double d=70.0D;
		double obj5=d.doubleValue();
		System.out.println("double value of:"+obj5);
		Character c='s';
		char obj6=c.charValue();
		System.out.println("character value of:"+obj6);
		Boolean b1=true;
		boolean obj7=b1.booleanValue();
		System.out.println("boolean value of:"+obj7);

	}

}
