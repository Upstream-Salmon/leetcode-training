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
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < asteroids.length; i++) {
            if (asteroids[i] > 0) {
                stack.push(asteroids[i]);
                continue;
            }
            int absVal = Math.abs(asteroids[i]);
            boolean alive = true;
            while (!stack.isEmpty() && stack.peek() > 0) {
                if (stack.peek() == absVal) {
                    stack.pop();
                    alive = false;
                    break;
                } else if (stack.peek() < absVal) {
                    stack.pop();
                } else {
                    alive = false;
                    break;
                }
            }
            if (alive) {
                stack.push(asteroids[i]);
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

// [5, 6, -7, 8, 9, -8, -9]
// ex : [-7, 8]
// i:0, stack[5]:
// i:1, stack[5,6]:
// i:2, stack[-7]: absVal:7
// i:3, stack[-7,8]:
// i:4, stack[-7,8,9]:
// i:5, stack[-7,8,9]: absVal:8
// i:6, stack[-7,8]: absVal:9 alive:false

// res[-7,8];
