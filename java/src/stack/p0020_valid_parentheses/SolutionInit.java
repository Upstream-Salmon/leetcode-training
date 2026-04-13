package stack.p0020_valid_parentheses;

import java.util.Deque;
import java.util.ArrayDeque;

public class SolutionInit {
    public boolean isValid(String s) {
        if (s == null || s.length() % 2 != 0)
            return false;
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(':
                    stack.push(')');
                    break;
                case '{':
                    stack.push('}');
                    break;
                case '[':
                    stack.push(']');
                    break;
                default:
                    if (stack.isEmpty() || stack.pop() != c)
                        return false;
                    break;
            }
        }
        return stack.isEmpty();
    }
}
