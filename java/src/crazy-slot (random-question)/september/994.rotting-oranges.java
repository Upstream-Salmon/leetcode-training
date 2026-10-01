/*
 * @lc app=leetcode id=994 lang=java
 *
 * [994] Rotting Oranges
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int[][] DIRS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int freshCount = 0;
        Queue<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    freshCount++;
                } else if (grid[r][c] == 2) {
                    q.offer(new int[] {r, c});
                }
            }
        }
        int time = 0;
        while (!q.isEmpty()) {
            if (freshCount == 0) {
                break;
            }
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] point = q.poll();
                int currR = point[0], currC = point[1];
                for (int[] DIR : DIRS) {
                    int nextR = currR + DIR[0], nextC = currC + DIR[1];
                    if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n
                            && grid[nextR][nextC] == 1) {
                        q.offer(new int[] {nextR, nextC});
                        freshCount--;
                        grid[nextR][nextC] = 2;
                    }
                }
            }
            time++;
        }
        return freshCount == 0 ? time : -1;
    }
}
// @lc code=end

