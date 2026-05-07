/*
 * @lc app=leetcode id=347 lang=java
 *
 * [347] Top K Frequent Elements
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0)
            return new int[0];
        Map<Integer, Integer> map = new HashMap<>(nums.length);
        for (int num : nums)
            map.put(num, map.getOrDefault(num, 0) + 1);

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (var entry : map.entrySet()) {
            int val = entry.getKey();
            int freq = entry.getValue();
            if (buckets[freq] == null)
                buckets[freq] = new ArrayList<>();
            buckets[freq].add(val);
        }

        int[] result = new int[k];
        int count = 0;
        for (int i = nums.length; i >= 0; i--) {
            if (buckets[i] == null)
                continue;
            for (int val : buckets[i]) {
                result[count] = val;
                count++;
                if (count == k)
                    return result;
            }
        }
        return result;
    }
}
// @lc code=end

