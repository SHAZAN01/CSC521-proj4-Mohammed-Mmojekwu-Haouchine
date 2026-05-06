public class PrefixEvaluator {

    public static boolean overflowOccurred = false;

    public static int evaluate(String prefix) {
        overflowOccurred = false;
        String[] tokens = prefix.trim().split("\\s+");
        StackImpl stack = new StackImpl(200);

        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            if (token.isEmpty()) continue;

            if (isOp(token)) {
                int a = parseNum(stack.pop());
                int b = parseNum(stack.pop());
                stack.push(String.valueOf(compute(token, a, b)));
            } else {
                stack.push(token);
            }
        }
        return parseNum(stack.pop());
    }

    private static boolean isOp(String t) {
        return t.equals("+") || t.equals("-") ||
               t.equals("*") || t.equals("/");
    }

    private static int parseNum(String t) {
        if (t == null) return 0;
        if (t.startsWith("^")) return -Integer.parseInt(t.substring(1));
        return Integer.parseInt(t);
    }

    private static int compute(String op, int A, int B) {
        int res;
        switch (op) {
            case "+":
                res = A + B;
                if (res > 127 || res < -128) { overflowOccurred = true; res = (byte) res; }
                break;
            case "-":
                res = A - B;
                if (res > 127 || res < -128) { overflowOccurred = true; res = (byte) res; }
                break;
            case "*":
                res = A * B;
                if (res > 127 || res < -128) { overflowOccurred = true; res = (byte) res; }
                break;
            case "/":
                if (B == 0) { System.out.println("Error: Division by zero!"); return 0; }
                res = A / B;
                break;
            default: res = 0;
        }
        return res;
    }
}
