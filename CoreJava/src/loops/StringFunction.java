package loops;

public class StringFunction {

	public static void main(String[] args) {
		String str1 = "Java Programming";
		String str2 = new String("Advanced Java");
		String str3 = "programming";
		
		System.out.println(str1);
		System.out.println(str2);
		
		// concatination using + operator
		String result = str1+" "+str2;
		System.out.println(result);
		
		//length
		int len=str1.length();
		System.out.println("Length of string: "+len);
		
		// any one character
		System.out.println("one character visible:" +str1.charAt(5));
         
		// substring
		System.out.println("Sub string:"+str1.substring(5));
		System.out.println("Sub string2:"+str2.substring(2, 8));
		
		//uppercase
		System.out.println("uppercase:"+str1.toUpperCase());
		
		//lowercase
		System.out.println("lowercase:"+str2.toLowerCase());
		
		//check contain in string
		System.out.println("contain is:"+str1.contains("Pro"));
		System.out.println("contain is:"+str1.contains("pro"));
		
		//check indexing value
		System.out.println("element of:"+str1.indexOf('P'));
		
		//replace the string
		System.out.println("Replace:"+str1.replace('v', 'w'));
		
		System.out.println("Replace character:"+str1.replace("java", "c language"));
		
		//check equality
		System.out.println("equal or not:"+str1.equals(str2));
		System.out.println("equal or not same character:"+str1.equals(str3));
		
		System.out.println("equal ignore:"+str1.equalsIgnoreCase(str3));
		
		//trim
		System.out.println(str3);
		System.out.println("trim string:"+str3.trim());
		
	    StringBuilder s = new StringBuilder(str1);
	    System.out.println("reverse:"+s.reverse());
	    
	    String rev = "";
	    for(int i=str2.length()-1; i>=0; i--)
	    {
	    	   //rev=rev+str1.charAt(i);
	    	System.out.print(str2.charAt(i));
	    }
	    //System.out.println(rev);
	    
	    //concat
	    System.out.println();
	    System.out.println(str2.concat(str3));
	    
	    //append
	    StringBuilder s1 =new StringBuilder(str1);
	   // System.out.println(s.append(str1));
	    //System.out.println(s1.append(str2));
	    
	    System.out.println(s1.append(" language"));
	    
	    
		
	}

}
