package StringPrograms;

import java.util.HashMap;
import java.util.Map;

/*
 * Program to count the frequency of each character in a string.
 * Example: "programming"
 */

public class CharacterCount {

    public static void main(String[] args) {

        // Input string
        String str = "programming";

        // HashMap to store character as key and frequency as value
        HashMap<Character, Integer> map = new HashMap<>();

        // Convert string to character array and iterate through each character
        for (char ch : str.toCharArray()) {

            /*
             * getOrDefault(ch, 0) returns:
             * - existing value if key is present
             * - 0 if key is not present
             * Then we add 1 to update frequency
             */
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Print character frequencies
        System.out.println("Character Frequencies:");
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}