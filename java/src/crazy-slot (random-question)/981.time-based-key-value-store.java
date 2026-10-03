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
    private Map<String, List<Node>> map;

    private static class Node {
        private String value;
        private int timestamp;

        public Node(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    public TimeMap() {
        this.map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        Node newNode = new Node(value, timestamp);
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(newNode);
    }

    public String get(String key, int timestamp) {
        List<Node> list = map.get(key);
        if (list == null) {
            return "";
        }
        int left = 0, right = list.size() - 1;
        String res = "";
        while (left <= right) {
            int mid = left + (right - left) / 2;
            Node curr = list.get(mid);
            int currTimestamp = curr.timestamp;
            if (currTimestamp <= timestamp) {
                res = curr.value;
                left = mid + 1;
            } else {
                right = mid - 1;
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

