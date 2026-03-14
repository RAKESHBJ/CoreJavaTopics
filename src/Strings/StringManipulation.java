package Strings;

public class StringManipulation {
	
	    public static void main(String[] args) {

	        String str = "  Java Programming  ";

	        // 1. Length
	        System.out.println("Length: " + str.length());

	        // 2. Trim (remove extra spaces)
	        String trimmed = str.trim();
	        System.out.println("Trimmed: '" + trimmed + "'");

	        // 3. Convert to Uppercase
	        System.out.println("Uppercase: " + trimmed.toUpperCase());

	        // 4. Convert to Lowercase
	        System.out.println("Lowercase: " + trimmed.toLowerCase());

	        // 5. Substring
	        System.out.println("Substring (0-4): " + trimmed.substring(0, 4));

	        // 6. Replace
	        System.out.println("Replace: " + trimmed.replace("Java", "Python"));

	        // 7. Contains
	        System.out.println("Contains 'Java'? " + trimmed.contains("Java"));

	        // 8. Concatenation
	        String newStr = trimmed.concat(" Language");
	        System.out.println("Concatenated: " + newStr);

	        // 9. Character at index
	        System.out.println("Character at index 2: " + trimmed.charAt(2));
	    }
	}
