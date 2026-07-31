/*
 * @lc app=leetcode id=84 lang=java
 *
 * [84] Largest Rectangle in Histogram
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] heightsWithSentinel = new int[n + 1];
        System.arraycopy(heights, 0, heightsWithSentinel, 0, n);
        heightsWithSentinel[n] = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && heightsWithSentinel[i] < heightsWithSentinel[stack.peek()]) {
                int h = heightsWithSentinel[stack.pop()];
                int leftIdx = stack.isEmpty() ? -1 : stack.peek();
                int w = i - leftIdx - 1;
                maxArea = Math.max(maxArea, w * h);
            }
            stack.push(i);
        }
        return maxArea;
    }
}
// @lc code=end

