package StringPrograms;

/*
 * Program to check if one string is a rotation of another.
 *
 * Logic:
 * If s2 is a rotation of s1, then s2 must be a substring
 * of (s1 + s1).
 *
 * Example:
 * s1 = "waterbottle"
 * s2 = "erbottlewat"
 * Output -> Rotation of string
 */

public class RotationCheck {

    public static void main(String[] args) {

        // Input strings
        String s1 = "waterbottle";
        String s2 = "erbottlewat";

        /*
         * Conditions:
         * 1. Both strings must have same length
         * 2. s2 must be substring of (s1 + s1)
         */
        if (s1 != null && s2 != null &&
            s1.length() == s2.length() &&
            (s1 + s1).contains(s2)) {

            System.out.println("Rotation of string");

        } else {
            System.out.println("Not a rotation");
        }
    }
}