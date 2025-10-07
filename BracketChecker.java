import java.util.Stack;

class BracketChecker {
    public static void main(String[] args) {
        String expr="({[]})";
        System.out.println(isBalancedRefactored(expr));
    }
    public static boolean isBalancedRefactored(String expr) {
        Stack<Character> stack = new Stack<>();
        for (char c : expr.toCharArray()) {
            // If it's an opening bracket push it
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
                // If it's a closing bracket check match
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    return false; // no opening bracket for this one
                }
                char top = stack.pop(); // take last opening
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false; // mismatch
                }
            }

        }
        return stack.isEmpty();
    }
}