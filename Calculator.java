import java.util.List;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================");
        System.out.println("  CSC521 Project 4 - Stack-Based Calculator");
        System.out.println("  Authors: Mohammed, Mmojekwu, Haouchine");
        System.out.println("============================================");
        System.out.println("Enter arithmetic expression ending with '='");
        System.out.println("Examples: 3+4*5=   80+80=   (-36+107)*5=");
        System.out.println("Type 'quit' to exit.");
        System.out.println();

        while (true) {
            System.out.print("Enter expression: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye!");
                break;
            }

            if (input.isEmpty()) continue;

            if (!input.endsWith("=")) {
                System.out.println("Error: Expression must end with '='");
                System.out.println();
                continue;
            }

            // EXTRA CREDIT: balanced parentheses check
            if (!isBalanced(input)) {
                System.out.println("*** EXTRA CREDIT: Unbalanced parentheses detected! ***");
                System.out.println();
                continue;
            }

            List<String> tokens = Tokenizer.tokenize(input);
            String prefix = InfixToPrefix.convert(tokens);
            System.out.println("Prefix notation : " + prefix);

            int result = PrefixEvaluator.evaluate(prefix);

            if (PrefixEvaluator.overflowOccurred) {
                System.out.println("*** overflow occurs! ***");
            }

            System.out.println("Result          : " + result);
            System.out.println();
        }

        scanner.close();
    }

    private static boolean isBalanced(String expr) {
        int count = 0;
        for (char c : expr.toCharArray()) {
            if (c == '(') count++;
            else if (c == ')') {
                count--;
                if (count < 0) return false;
            }
        }
        return count == 0;
    }
}
