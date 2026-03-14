package StringPrograms;

/*
 * Program to count the number of vowels and consonants in a string.
 */

public class VowelConsonantCount {

    public static void main(String[] args) {

        // Input string
        String str = "Hello World";

        // Counters for vowels and consonants
        int vowels = 0;
        int consonants = 0;

        // Convert string to lowercase to simplify comparison
        str = str.toLowerCase();

        // Loop through each character of the string
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Check if character is an alphabet letter
            if (ch >= 'a' && ch <= 'z') {

                // Check if character is a vowel
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    // If not vowel, it is a consonant
                    consonants++;
                }
            }
        }

        // Display results
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}