import java.util.*;

public class CaseStudy5 {
    // ---------- Simple Calculator ----------
    public static void calculator(Scanner sc) {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        double result;
        switch (op) {
            case '+':
                result = a + b;
                System.out.println("Result: " + result);
                break;
            case '-':
                result = a - b;
                System.out.println("Result: " + result);
                break;
            case '*':
                result = a * b;
                System.out.println("Result: " + result);
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: Division by zero!");
                } else {
                    result = a / b;
                    System.out.println("Result: " + result);
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }
    }
    // ---------- Turing Machine: Caesar Cipher ----------
    public static void caesarCipher(Scanner sc) {
        sc.nextLine(); // clear buffer
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter shift value: ");
        int shift = sc.nextInt();
        String result = "";
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isLowerCase(ch) ? 'a' : 'A';
                char encrypted = (char) ((ch - base + shift) % 26 + base);
                result += encrypted;
            } else {
                result += ch;
            }
        }
        System.out.println("Encrypted Text: " + result);
    }
    // ---------- Turing Machine: Bubble Sort ----------
    public static void bubbleSort(Scanner sc) {
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
// Bubble Sort Logic
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
// swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    // Main Menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Case Study 5 ===");
            System.out.println("1. Simple Calculator");
            System.out.println("2. Caesar Cipher (Turing Machine)");
            System.out.println("3. Bubble Sort (Turing Machine)");
            System.out.println("4. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    calculator(sc);
                    break;
                case 2:
                    caesarCipher(sc);
                    break;
                case 3:
                    bubbleSort(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                    default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
