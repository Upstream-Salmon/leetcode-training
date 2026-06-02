/*
 * @lc app=leetcode id=695 lang=java
 *
 * [695] Max Area of Island
 */

// @lc code=start
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int maxCount = 0;
        boolean[][] visited = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1 && !visited[r][c]) {
                    int currCount = dfs(grid, r, c, visited);
                    maxCount = Math.max(maxCount, currCount);
                }
            }
        }
        return maxCount;
    }

    private int dfs(int[][] grid, int r, int c, boolean[][] visited) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length)
            return 0;
        if (grid[r][c] == 0)
            return 0;
        if (visited[r][c])
            return 0;
        visited[r][c] = true;
        return 1 + dfs(grid, r - 1, c, visited) + dfs(grid, r + 1, c, visited)
                + dfs(grid, r, c - 1, visited) + dfs(grid, r, c + 1, visited);
    }
}
// @lc code=end

