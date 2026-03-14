package StringPrograms;

public class MovetheFirstchar {

	/*
	 * Program to move the first character of a string to the end of the string.
	 * Example: "Client" -> "lientC"
	 */

	    public static void main(String[] args) {

	        // Original string
	        String str = "Client";

	        if (str != null && str.length() > 1) {

	        // charAt(0) gets the first character
	        // Concatenate them to move first character to the end
	      
	        //   String result = str.substring(1) + str.charAt(0);
	         
	         String result = str.substring(1) + str.substring(0, 1);

	        // Print the modified string
	         System.out.println("Move the First character to the end of the string : " + result);

	        } 
	    }
}