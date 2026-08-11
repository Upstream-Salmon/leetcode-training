/*
 * @lc app=leetcode id=560 lang=java
 *
 * [560] Subarray Sum Equals K
 */

// @lc code=start
class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0, currSum = 0;
        Map<Integer, Integer> map = new HashMap<>(nums.length);
        map.put(0, 1);
        for (int num : nums) {
            currSum += num;
            int target = currSum - k;
            if (map.containsKey(target)) {
                count += map.get(target);
            }
            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}
// @lc code=end

