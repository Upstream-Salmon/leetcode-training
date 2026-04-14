package stack.p0155_min_stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class MinStackInit {
    private final Deque<Integer> stack;
    private final Deque<Integer> minStack;

    public MinStackInit() {
        this.stack = new ArrayDeque<>();
        this.minStack = new ArrayDeque<>();
    }

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val <= minStack.peek())
            minStack.push(val);
    }

    public void pop() {
        if (stack.pop().equals(minStack.peek()))
            minStack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
