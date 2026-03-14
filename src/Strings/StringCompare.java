package Strings;

public class StringCompare {

	 public static void main(String[] args) {

	        String s1 = "Java";
	        String s2 = "Java";
	        String s3 = new String("Java");
	        String s4 = "java";

	        //Equals() - compares content -> It compares the actual data (values/content) inside objects.
	        System.out.println(s1.equals(s2));   // true  - [String pool}
	        System.out.println(s1.equals(s3));   // true 
	        System.out.println(s1.equals(s4));   // false - [Different object]
	        System.out.println(s1.equalsIgnoreCase(s3));  //true
	        
	        //== - compare reference -> It checks whether two references point to the same memory location.
	        System.out.println(s1 == s2);        // true
	        System.out.println(s1==s3);			// false
	        System.out.println(s1==s4);         //false
	        System.out.println(s1.equalsIgnoreCase(s4));    //true 
	    }
}
