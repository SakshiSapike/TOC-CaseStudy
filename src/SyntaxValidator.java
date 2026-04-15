import java.util.*;
public class SyntaxValidator {
    // Check balanced parentheses
    public static boolean isBalanced(String expr) {
        Stack<Character> stack = new Stack<>();
        for (char ch : expr.toCharArray()) {
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) return false;
                stack.pop();
            }

        }
        return stack.isEmpty();
    }
    // Check valid characters only
    public static boolean isValidCharacters(String expr) {
        return expr.matches("[a-zA-Z0-9+\\-*/()\\s]+");
    }
    // Check valid syntax using CFG-like logic
    public static boolean isValidExpression(String expr) {
        if (expr == null || expr.trim().isEmpty()) return false;
// Step 1: Character validation
        if (!isValidCharacters(expr)) return false;
// Step 2: Parentheses check
        if (!isBalanced(expr)) return false;
// Remove spaces
        String s = expr.replaceAll("\\s+", "");
// Step 3: Expression should not start or end with operator
        if (isOperator(s.charAt(0)) || isOperator(s.charAt(s.length() - 1))) {
            return false;
        }
// Step 4: Check sequence rules
        for (int i = 0; i < s.length() - 1; i++) {
            char curr = s.charAt(i);
            char next = s.charAt(i + 1);
// Operator followed by operator → invalid
            if (isOperator(curr) && isOperator(next)) {
                return false;
            }

// '(' followed by operator → invalid
            if (curr == '(' && isOperator(next)) {
                return false;
            }
// operator followed by ')' → invalid
            if (isOperator(curr) && next == ')') {
                return false;
            }
        }
        return true;
    }
    // Helper function
    public static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Syntax Validator (CFG Based) ===");
        System.out.print("Enter expression: ");
        String expr = sc.nextLine();
        if (isValidExpression(expr)) {
            System.out.println("Valid Expression ");
        } else {
            System.out.println("Invalid Expression ");
        }
    }
}