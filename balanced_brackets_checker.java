import java.util.Stack;

public class BalancedBrackets {
    public static void main(String[] args) {
        String expression = "{[()]}";
        Stack<Character> stack = new Stack<>();
        boolean valid = true;

        for (char ch : expression.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    valid = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {
                    valid = false;
                    break;
                }
            }
        }

        System.out.println(valid && stack.isEmpty()
                ? "Balanced" : "Not Balanced");
    }
}
