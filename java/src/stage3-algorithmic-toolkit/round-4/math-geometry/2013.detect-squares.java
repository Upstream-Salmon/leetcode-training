/*
 * @lc app=leetcode id=2013 lang=java
 *
 * [2013] Detect Squares
 */

// @lc code=start

import java.util.ArrayList;

class DetectSquares {
    private int[][] counts;

    private List<int[]> list;

    public DetectSquares() {
        this.counts = new int[1001][1001];
        this.list = new ArrayList<>();
    }

    public void add(int[] point) {
        int px = point[0], py = point[1];
        counts[px][py]++;
        list.add(new int[] {px, py});
    }

    public int count(int[] point) {
        int tx = point[0], ty = point[1], sqCount = 0;
        for (int[] l : list) {
            int px = l[0], py = l[1];
            if (Math.abs(px - tx) != Math.abs(py - ty) || px == tx) {
                continue;
            }
            int pointACount = counts[px][ty], pointBCount = counts[tx][py];
            sqCount += pointACount * pointBCount;
        }
        return sqCount;
    }
}

/**
 * Your DetectSquares object will be instantiated and called as such: DetectSquares obj = new
 * DetectSquares(); obj.add(point); int param_2 = obj.count(point);
 */
// @lc code=end

