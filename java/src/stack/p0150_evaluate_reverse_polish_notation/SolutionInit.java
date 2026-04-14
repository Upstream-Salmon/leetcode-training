package stack.p0150_evaluate_reverse_polish_notation;

import java.util.Deque;
import java.util.ArrayDeque;

public class SolutionInit {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            if (!"+-*/".contains(token)) {
                stack.push(Integer.parseInt(token));
            } else {
                int b = stack.pop();
                int a = stack.pop();
                int res = switch (token) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    case "/" -> a / b;
                    default -> 0;
                };
                stack.push(res);
            }
        }
        return stack.pop();
    }
}
