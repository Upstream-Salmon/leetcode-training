/*
 * @lc app=leetcode id=2013 lang=java
 *
 * [2013] Detect Squares
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;

class DetectSquares {
    List<int[]> points;
    Map<Integer, Map<Integer, Integer>> count;

    public DetectSquares() {
        points = new ArrayList<>();
        count = new HashMap<>();
    }

    public void add(int[] point) {
        points.add(point);
        Map<Integer, Integer> yMap = count.computeIfAbsent(point[0], k -> new HashMap<>());
        yMap.put(point[1], yMap.getOrDefault(point[1], 0) + 1);
    }

    public int count(int[] point) {
        int px = point[0], py = point[1];
        int totalSq = 0;
        for (int[] rp : points) {
            int rx = rp[0], ry = rp[1];
            if (Math.abs(px - rx) != Math.abs(py - ry) || px == rx) {
                continue;
            }
            if (!count.get(rx).containsKey(py) || !count.containsKey(px)
                    || !count.get(px).containsKey(ry)) {
                continue;
            }
            int pCount1 = count.get(rx).get(py);
            int pCount2 = count.get(px).get(ry);
            totalSq += pCount1 * pCount2;
        }
        return totalSq;
    }
}

/**
 * Your DetectSquares object will be instantiated and called as such: DetectSquares obj = new
 * DetectSquares(); obj.add(point); int param_2 = obj.count(point);
 */
// @lc code=end

