/*
 * @lc app=leetcode id=347 lang=java
 *
 * [347] Top K Frequent Elements
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0)
            return new int[0];
        int[] result = new int[k];
        Map<Integer, Integer> map = new HashMap(nums.length);
        for (int num : nums)
            map.put(num, map.getOrDefault(num, 0) + 1);
        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int key : map.keySet()) {
            if (buckets[map.get(key)] == null)
                buckets[map.get(key)] = new ArrayList<>();
            buckets[map.get(key)].add(key);
        }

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
        return new int[0];
    }
}
// @lc code=end

