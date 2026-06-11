/*
 * @lc app=leetcode id=329 lang=java
 *
 * [329] Longest Increasing Path in a Matrix
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] inDegree = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                for (int[] DIR : DIRS) {
                    int nextR = r + DIR[0];
                    int nextC = c + DIR[1];
                    if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n
                            && matrix[r][c] < matrix[nextR][nextC]) {
                        inDegree[nextR][nextC]++;
                    }
                }
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (inDegree[r][c] == 0) {
                    q.offer(r * n + c);
                }
            }
        }
        int lip = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int curr = q.poll();
                int currR = curr / n;
                int currC = curr % n;
                for (int[] DIR : DIRS) {
                    int nextR = currR + DIR[0];
                    int nextC = currC + DIR[1];
                    if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n
                            && matrix[currR][currC] < matrix[nextR][nextC]) {
                        inDegree[nextR][nextC]--;
                        if (inDegree[nextR][nextC] == 0) {
                            q.offer(nextR * n + nextC);
                        }
                    }
                }
            }
            lip++;
        }
        return lip;
    }
}
// @lc code=end

