package NumbersPrograms;

public class PalindromeNumber {
 
	public static void main(String[] args) {
        int num = 121;
        int original = num;
        int reversed = 0;

        while (num > 0) {
            reversed = reversed * 10 + (num % 10);
            num /= 10;
        }

        if (original == reversed)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome");
    }
}