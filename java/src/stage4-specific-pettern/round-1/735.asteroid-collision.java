/*
 * @lc app=leetcode id=735 lang=java
 *
 * [735] Asteroid Collision
 */

// @lc code=start
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int curr : asteroids) {
            boolean alive = true;
            while (curr < 0 && !stack.isEmpty() && stack.peek() > 0) {
                if (stack.peek() < -curr) {
                    stack.pop();
                    continue;
                } else if (stack.peek() == -curr) {
                    stack.pop();
                    alive = false;
                    break;
                } else {
                    alive = false;
                    break;
                }
            }
            if (alive) {
                stack.push(curr);
            }
        }
        int[] res = new int[stack.size()];
        for (int i = stack.size() - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }
        return res;
    }
}
// @lc code=end

