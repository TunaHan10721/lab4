package exercise2;

/**
 * EquationReverser.java
 * Your Name:        İbrahim Tunahan Çakmak
 * Your Student ID:  240446033
 * Your Date:        25.12.2026
 */
public class EquationReverser {

    public static String reverseEquation(String equation) {
        TokenStack stack = new TokenStack();
        int i = 0;

        while (i < equation.length()) {
            char current = equation.charAt(i);

            // If digit, read the whole number as a single token
            if (Character.isDigit(current)) {
                int start = i;
                while (i < equation.length() && Character.isDigit(equation.charAt(i))) {
                    i++;
                }
                stack.push(equation.substring(start, i));
            }
            // Otherwise, push the operator
            else {
                stack.push(String.valueOf(current));
                i++;
            }
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }
}
