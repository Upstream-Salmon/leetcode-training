/*
 * @lc app=leetcode id=981 lang=java
 *
 * [981] Time Based Key-Value Store
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class TimeMap {
    private final Map<String, List<TimeNode>> map;

    private static final class TimeNode {
        String value;
        int timestamp;

        public TimeNode(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    public TimeMap() {
        this.map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        TimeNode node = new TimeNode(value, timestamp);
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(node);
    }

    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }
        List<TimeNode> valList = map.get(key);
        int left = 0, right = valList.size() - 1;
        String res = "";
        while (left <= right) {
            int mid = left + (right - left) / 2;
            TimeNode curr = valList.get(mid);
            if (curr.timestamp > timestamp) {
                right = mid - 1;
            } else {
                res = curr.value;
                left = mid + 1;
            }
        }
        return res;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such: TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp); String param_2 = obj.get(key,timestamp);
 */
// @lc code=end

