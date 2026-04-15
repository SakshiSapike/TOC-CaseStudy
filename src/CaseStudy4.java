import java.util.*;
public class CaseStudy4 {
    // ---------- PDA: Check Balanced Parentheses ----------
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
    // ---------- PDA: Syntax Validation ----------
    public static boolean isValidExpression(String expr) {
        if (!expr.matches("[a-zA-Z0-9+\\-*/()\\s]+")) return false;
        if (!isBalanced(expr)) return false;
        String s = expr.replaceAll("\\s+", "");
// Check start/end operator
        if (isOperator(s.charAt(0)) || isOperator(s.charAt(s.length() - 1))) {
            return false;

        }
// Check invalid operator sequence
        for (int i = 0; i < s.length() - 1; i++) {
            char curr = s.charAt(i);
            char next = s.charAt(i + 1);
            if (isOperator(curr) && isOperator(next)) {
                return false;
            }
        }
        return true;
    }
    // ---------- Operator Check ----------
    public static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }
    // ---------- Post Machine: Unary Addition ----------
    public static String unaryAddition(String a, String b) {
        if (!a.matches("1+") || !b.matches("1+")) {
            return "Invalid Unary Input!";
        }
        return a + b; // Post machine logic
    }
    // Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Case Study 4 ===");
            System.out.println("1. PDA Syntax Checker");
            System.out.println("2. Unary Addition (Post Machine)");
            System.out.println("3. Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer
            switch (choice) {case 1:
                System.out.print("Enter expression: ");
                String expr = sc.nextLine();
                if (isValidExpression(expr)) {
                    System.out.println("Valid Expression");
                } else {
                    System.out.println("Invalid Expression");
                }
                break;
                case 2:
                    System.out.print("Enter first unary number: ");
                    String a = sc.nextLine();
                    System.out.print("Enter second unary number: ");
                    String b = sc.nextLine();
                    System.out.println("Result: " + unaryAddition(a, b));
                    break;
                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}