/*
 * @lc app=leetcode id=155 lang=java
 *
 * [155] Min Stack
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

class MinStack {
    Deque<Integer> stack;
    Deque<Integer> stackForMin;

    public MinStack() {
        this.stack = new ArrayDeque<>();
        this.stackForMin = new ArrayDeque<>();
    }

    public void push(int value) {
        stack.push(value);
        if (stackForMin.isEmpty()) {
            stackForMin.push(value);
        } else {
            int minValue = Math.min(stackForMin.peek(), value);
            stackForMin.push(minValue);
        }
    }

    public void pop() {
        if (stack.isEmpty()) {
            return;
        }
        stack.pop();
        stackForMin.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return stackForMin.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such: MinStack obj = new MinStack();
 * obj.push(value); obj.pop(); int param_3 = obj.top(); int param_4 = obj.getMin();
 */
// @lc code=end

// push 4, push 5 getMin top pop getMin
// org 4
// min 4

// 4
// 5
// 4
