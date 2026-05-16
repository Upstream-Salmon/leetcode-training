/*
 * @lc app=leetcode id=417 lang=java
 *
 * [417] Pacific Atlantic Water Flow
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0)
            return result;
        int m = heights.length, n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            dfs(heights, r, 0, pacific, 0);
        }
        for (int c = 0; c < n; c++) {
            dfs(heights, 0, c, pacific, 0);
        }
        for (int c = 0; c < n; c++) {
            dfs(heights, m - 1, c, atlantic, 0);
        }
        for (int r = 0; r < m; r++) {
            dfs(heights, r, n - 1, atlantic, 0);
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }
        return result;
    }

    private void dfs(int[][] heights, int r, int c, boolean[][] visited, int prevHeight) {
        if (r < 0 || r >= heights.length || c < 0 || c >= heights[0].length) {
            return;
        }
        if (heights[r][c] < prevHeight)
            return;
        if (visited[r][c])
            return;
        visited[r][c] = true;
        dfs(heights, r - 1, c, visited, heights[r][c]);
        dfs(heights, r + 1, c, visited, heights[r][c]);
        dfs(heights, r, c - 1, visited, heights[r][c]);
        dfs(heights, r, c + 1, visited, heights[r][c]);
    }
}
// @lc code=end

