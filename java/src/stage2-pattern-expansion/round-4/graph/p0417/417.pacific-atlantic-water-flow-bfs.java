/*
 * @lc app=leetcode id=417 lang=java
 *
 * [417] Pacific Atlantic Water Flow
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0)
            return result;
        int m = heights.length, n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        Queue<int[]> pacificQ = new ArrayDeque<>();
        Queue<int[]> atlanticQ = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            pacificQ.offer(new int[] {r, 0});
            pacific[r][0] = true;
            atlanticQ.offer(new int[] {r, n - 1});
            atlantic[r][n - 1] = true;
        }
        for (int c = 0; c < n; c++) {
            pacificQ.offer(new int[] {0, c});
            pacific[0][c] = true;
            atlanticQ.offer(new int[] {m - 1, c});
            atlantic[m - 1][c] = true;
        }
        bfs(heights, pacificQ, pacific);
        bfs(heights, atlanticQ, atlantic);
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }
        return result;
    }

    private void bfs(int[][] heights, Queue<int[]> q, boolean[][] visited) {
        int m = heights.length, n = heights[0].length;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int currR = curr[0], currC = curr[1];
            for (int[] DIR : DIRS) {
                int nextR = currR + DIR[0];
                int nextC = currC + DIR[1];
                if (nextR >= 0 && nextR < m && nextC >= 0 && nextC < n && !visited[nextR][nextC]
                        && heights[currR][currC] <= heights[nextR][nextC]) {
                    q.offer(new int[] {nextR, nextC});
                    visited[nextR][nextC] = true;
                }
            }
        }
    }
}
// @lc code=end

