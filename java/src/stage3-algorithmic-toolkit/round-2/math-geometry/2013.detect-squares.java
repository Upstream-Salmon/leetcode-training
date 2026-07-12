/*
 * @lc app=leetcode id=2013 lang=java
 *
 * [2013] Detect Squares
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class DetectSquares {
    private int[][] count;
    private List<int[]> list;

    public DetectSquares() {
        count = new int[1001][1001];
        list = new ArrayList<>();
    }

    public void add(int[] point) {
        count[point[0]][point[1]]++;
        list.add(point);
    }

    public int count(int[] point) {
        int px = point[0], py = point[1], totalCount = 0;
        for (int[] curr : list) {
            int currX = curr[0];
            int currY = curr[1];
            if (Math.abs(currX - px) != Math.abs(currY - py) || px == currX) {
                continue;
            }
            totalCount += count[currX][py] * count[px][currY];
        }
        return totalCount;
    }
}

/**
 * Your DetectSquares object will be instantiated and called as such: DetectSquares obj = new
 * DetectSquares(); obj.add(point); int param_2 = obj.count(point);
 */
// @lc code=end

