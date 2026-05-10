package stack.p0022_generate_parentheses;

import java.util.ArrayList;
import java.util.List;

public class SolutionInit {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder stack = new StringBuilder();

        backTrace(0, 0, n, stack, res);
        return res;
    }

    private void backTrace(int openN, int closeN, int n, StringBuilder stack, List<String> res) {
        if (openN == n && closeN == n) {
            res.add(stack.toString());
            return;
        }

        if (openN < n) {
            stack.append("(");
            backTrace(openN + 1, closeN, n, stack, res);
            stack.deleteCharAt(stack.length() - 1);
        }

        if (closeN < openN) {
            stack.append(")");
            backTrace(openN, closeN + 1, n, stack, res);
            stack.deleteCharAt(stack.length() - 1);
        }
    }
}
