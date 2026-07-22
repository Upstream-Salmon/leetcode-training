/*
 * @lc app=leetcode id=2013 lang=java
 *
 * [2013] Detect Squares
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashSet;

class DetectSquares {
    private final List<int[]> list;
    private final int[][] count;

    public DetectSquares() {
        list = new ArrayList<>();
        count = new int[1001][1001];
    }

    public void add(int[] point) {
        list.add(new int[] {point[0], point[1]});
        count[point[0]][point[1]]++;
    }

    public int count(int[] point) {
        int total = 0;
        int px = point[0];
        int py = point[1];
        for (int[] l : list) {
            int lx = l[0];
            int ly = l[1];
            if (px == lx || Math.abs(px - lx) != Math.abs(py - ly)) {
                continue;
            }
            total += count[lx][py] * count[px][ly];
        }
        return total;
    }
}

/**
 * Your DetectSquares object will be instantiated and called as such: DetectSquares obj = new
 * DetectSquares(); obj.add(point); int param_2 = obj.count(point);
 */
// @lc code=end

