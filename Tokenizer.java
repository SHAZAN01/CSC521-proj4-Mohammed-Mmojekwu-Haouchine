import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    public static List<String> tokenize(String input) {
        List<String> tokens = new ArrayList<>();
        input = input.trim();
        if (input.endsWith("=")) {
            input = input.substring(0, input.length() - 1).trim();
        }

        int i = 0;
        int len = input.length();

        while (i < len) {
            char c = input.charAt(i);

            if (c == ' ') { i++; continue; }

            if (c == '-') {
                boolean isUnary = tokens.isEmpty() ||
                                  tokens.get(tokens.size() - 1).equals("(");
                if (isUnary) {
                    i++;
                    StringBuilder num = new StringBuilder("-");
                    while (i < len && Character.isDigit(input.charAt(i))) {
                        num.append(input.charAt(i++));
                    }
                    tokens.add(num.toString());
                    continue;
                }
            }

            if (Character.isDigit(c)) {
                StringBuilder num = new StringBuilder();
                while (i < len && Character.isDigit(input.charAt(i))) {
                    num.append(input.charAt(i++));
                }
                tokens.add(num.toString());
                continue;
            }

            if (c == '+' || c == '-' || c == '*' || c == '/' ||
                c == '(' || c == ')') {
                tokens.add(String.valueOf(c));
                i++;
                continue;
            }
            i++;
        }
        return tokens;
    }
}
