/*
 * @lc app=leetcode id=417 lang=java
 *
 * [417] Pacific Atlantic Water Flow
 */

// @lc code=start

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

class Solution {
    private int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0)
            return result;
        int m = heights.length, n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        Queue<int[]> pacificQueue = new ArrayDeque<>();
        Queue<int[]> atlanticQueue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            pacificQueue.offer(new int[] {r, 0});
            pacific[r][0] = true;
            atlanticQueue.offer(new int[] {r, n - 1});
            atlantic[r][n - 1] = true;
        }
        for (int c = 0; c < n; c++) {
            pacificQueue.offer(new int[] {0, c});
            pacific[0][c] = true;
            atlanticQueue.offer(new int[] {m - 1, c});
            atlantic[m - 1][c] = true;
        }
        bfs(heights, pacificQueue, pacific);
        bfs(heights, atlanticQueue, atlantic);
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c])
                    result.add(List.of(r, c));
            }
        }
        return result;
    }

    private void bfs(int[][] heights, Queue<int[]> queue, boolean[][] visited) {
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int currR = curr[0];
            int currC = curr[1];
            for (int[] dir : dirs) {
                int nextR = currR + dir[0];
                int nextC = currC + dir[1];
                if (nextR >= 0 && nextR < heights.length && nextC >= 0 && nextC < heights[0].length
                        && !visited[nextR][nextC]) {
                    if (heights[currR][currC] <= heights[nextR][nextC]) {
                        queue.offer(new int[] {nextR, nextC});
                        visited[nextR][nextC] = true;
                    }
                }
            }
        }
    }
}
// @lc code=end

