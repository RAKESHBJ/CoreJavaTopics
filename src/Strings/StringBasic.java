package Strings;

/* String is a sequence of characters stored as an object and used to store text (sequence of characters).
 *  Immutable means once created, the value cannot be changed.
 *  String Basic Operations
*/

public class StringBasic {

    public static void main(String[] args) {

    	//String Literals
        String name = "Rahul";
        System.out.println("Name: " + name);
        
        //Length
        int len = name.length();
        System.out.println("Length: " + len);
        
        //Case conversion
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Lowercase: " + name.toLowerCase());
  
        String text = "Hello World!";
        //Substring
        String sub = text.substring(0, 5);
        String sub1 = text.substring(6);
        System.out.println("Substring for first: " + sub);
        System.out.println("Substring for second: " + sub1);
        
        //Trim whitespace
        String padded ="text   ";
        String trimmed = padded.trim();
        System.out.println("Trim string: " + padded);
    }
}