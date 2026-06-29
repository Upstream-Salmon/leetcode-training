/*
 * @lc app=leetcode id=2013 lang=java
 *
 * [2013] Detect Squares
 */

// @lc code=start

import java.util.ArrayList;

class DetectSquares {
    private int[][] counts;

    private List<int[]> points;

    public DetectSquares() {
        counts = new int[1001][1001];
        points = new ArrayList<>();
    }

    public void add(int[] point) {
        int x = point[0], y = point[1];
        counts[x][y]++;
        points.add(point);
    }

    public int count(int[] point) {
        int x1 = point[0], y1 = point[1];
        int totalSquares = 0;
        for (int[] p3 : points) {
            int x3 = p3[0], y3 = p3[1];
            if (x1 == x3 || y1 == y3 || Math.abs(x1 - x3) != Math.abs(y1 - y3)) {
                continue;
            }
            totalSquares += counts[x1][y3] * counts[x3][y1];
        }
        return totalSquares;
    }
}

/**
 * Your DetectSquares object will be instantiated and called as such: DetectSquares obj = new
 * DetectSquares(); obj.add(point); int param_2 = obj.count(point);
 */
// @lc code=end

