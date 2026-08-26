/*
 * @lc app=leetcode id=735 lang=java
 *
 * [735] Asteroid Collision
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        if (asteroids == null || asteroids.length == 0) {
            return new int[0];
        }
        Deque<Integer> stack = new ArrayDeque<>();
        for (int ast : asteroids) {
            if (ast > 0) {
                stack.push(ast);
            } else {
                boolean alive = true;
                while (!stack.isEmpty() && stack.peek() > 0) {
                    if (-ast < stack.peek()) {
                        alive = false;
                        break;
                    } else if (-ast == stack.peek()) {
                        stack.pop();
                        alive = false;
                        break;
                    } else {
                        stack.pop();
                    }
                }
                if (alive) {
                    stack.push(ast);
                }
            }
        }
        int[] res = new int[stack.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }
        return res;
    }
}
// @lc code=end

