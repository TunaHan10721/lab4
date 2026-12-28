package exercise1;

/**
 * Your Name:        İbrahim Tunahan Çakmak
 * Your Student ID:  240446033
 * Your Date:        25.12.2026
 */
public class BalancedBrackets {

    public static boolean isBalanced(String s) {
        BracketStack stack = new BracketStack();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            // Opening bracket -> push
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            }
            // Closing bracket -> check stack and match
            else if (current == ')' || current == ']' || current == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char opening = stack.pop();
                if (!isMatchingPair(opening, current)) {
                    return false;
                }
            }
        }

        // Balanced only if no unclosed opening brackets remain
        return stack.isEmpty();
    }

    private static boolean isMatchingPair(char opening, char closing) {
        if (opening == '(' && closing == ')') return true;
        if (opening == '[' && closing == ']') return true;
        if (opening == '{' && closing == '}') return true;
        return false;
    }
}
