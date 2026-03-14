package StringPrograms;

/*
 * Program to reverse a string without using the built-in reverse() method.
 */

public class ReverseString {

    public static void main(String[] args) {

        // Original string
        String str = "Hello World!";
        
        // Variable to store the reversed string
        String reversed = "";

        // Loop through the string from last character to first
        for (int i = str.length() - 1; i >= 0; i--) {
            
        // Append each character to the reversed string
            reversed += str.charAt(i);
        }

        // Print the reversed string
        System.out.println("Reversed: " + reversed);
    }
}