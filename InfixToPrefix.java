import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InfixToPrefix {

    private static int precedence(String op) {
        if (op.equals("+") || op.equals("-")) return 1;
        if (op.equals("*") || op.equals("/")) return 2;
        return 0;
    }

    private static boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") ||
               t.equals("*") || t.equals("/");
    }

    private static String toPrefixNum(String token) {
        if (token.startsWith("-")) return "^" + token.substring(1);
        return token;
    }

    public static String convert(List<String> infixTokens) {
        List<String> rev = new ArrayList<>(infixTokens);
        Collections.reverse(rev);

        for (int i = 0; i < rev.size(); i++) {
            if      (rev.get(i).equals("(")) rev.set(i, ")");
            else if (rev.get(i).equals(")")) rev.set(i, "(");
        }

        StackImpl ops = new StackImpl(200);
        List<String> out = new ArrayList<>();

        for (String token : rev) {
            if (token.equals("(")) {
                ops.push(token);
            } else if (token.equals(")")) {
                while (!ops.isEmpty() && !ops.peek().equals("(")) {
                    out.add(ops.pop());
                }
                ops.pop();
            } else if (isOperator(token)) {
                while (!ops.isEmpty() && isOperator(ops.peek()) &&
                       precedence(ops.peek()) > precedence(token)) {
                    out.add(ops.pop());
                }
                ops.push(token);
            } else {
                out.add(toPrefixNum(token));
            }
        }
        while (!ops.isEmpty()) out.add(ops.pop());

        Collections.reverse(out);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < out.size(); i++) {
            if (i > 0) sb.append(" ");
            sb.append(out.get(i));
        }
        return sb.toString();
    }
}
