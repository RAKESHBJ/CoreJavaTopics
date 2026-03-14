package StringPrograms;

import java.util.LinkedHashMap;
import java.util.Map;

/*
 * Program to find the first non-repeated character in a string.
 * Example: "swiss"
 */

public class FirstNonRepeated {

    public static void main(String[] args) {

        // Input string
        String str = "swiss";

        /*
         * LinkedHashMap is used to maintain insertion order.
         * Key   -> Character
         * Value -> Frequency of character
         */
        Map<Character, Integer> map = new LinkedHashMap<>();

        // Count frequency of each character
        for (char ch : str.toCharArray()) {

            /*
             * getOrDefault(ch, 0) returns:
             * - existing value if character is already present
             * - 0 if character is not present
             */
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Find and print the first character with frequency 1
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                System.out.println("First non-repeated character: " + entry.getKey());
                break;  // Stop after finding the first one
            }
        }
    }
}