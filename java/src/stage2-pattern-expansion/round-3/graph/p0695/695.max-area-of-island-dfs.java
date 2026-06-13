/*
 * @lc app=leetcode id=695 lang=java
 *
 * [695] Max Area of Island
 */

// @lc code=start
class Solution {
    private static int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0)
            return 0;
        int m = grid.length, n = grid[0].length;
        int maxCount = 0;
        boolean[][] visited = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (!visited[r][c] && grid[r][c] == 1)
                    maxCount = Math.max(maxCount, dfs(grid, r, c, visited));
            }
        }
        return maxCount;
    }

    private int dfs(int[][] grid, int r, int c, boolean[][] visited) {
        int m = grid.length, n = grid[0].length;
        if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == 0)
            return 0;
        if (visited[r][c])
            return 0;
        visited[r][c] = true;
        int count = 0;
        for (int[] DIR : DIRS) {
            int nextR = r + DIR[0];
            int nextC = c + DIR[1];
            count += dfs(grid, nextR, nextC, visited);
        }
        return count + 1;
    }
}
// @lc code=end

