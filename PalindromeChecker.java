
import java.util.Stack;
class PalindromeChecker {
    public static void main(String[] args) {
        String input1 = "Maha";
        String input2 = "Level";

        System.out.println(isPalindrome(input1));
        System.out.println(isPalindrome(input2));
    }

    public static boolean isPalindrome(String input) {
        String lowercased = input.toLowerCase();
        Stack<Character> stack = new Stack<>();
        for (char charOfWord : lowercased.toCharArray()) {
            stack.push(charOfWord);
        }

        // Build reversed string
        StringBuilder reversed = new StringBuilder();
        while(!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        // Compare 'lowercased' with the reversed string.
        if (reversed.toString().equals(lowercased)) {
            return true;
        } else {
            return false;
        }
    }
}