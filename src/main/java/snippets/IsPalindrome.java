package snippets;

/**
 * Checks if a string is a palindrome.
 */
public class IsPalindrome {

    public static boolean isPalindrome(String input) {
        if (input == null) return false;
        String reversed = new StringBuilder(input).reverse().toString();
        return input.equalsIgnoreCase(reversed);
    }
}

