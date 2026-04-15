package stack.p0739_daily_temperaturess;

import java.util.ArrayDeque;
import java.util.Deque;

public class SolutionInit {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int topIdx = stack.pop();
                result[topIdx] = i - topIdx;
            }
            stack.push(i);
        }
        return result;
    }
}
