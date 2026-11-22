/*
 * @lc app=leetcode id=169 lang=java
 *
 * [169] Majority Element
 */

// @lc code=start
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;
        for (int num : nums) {
            if (num == candidate) {
                count++;
            } else {
                count--;
            }
            if (count < 0) {
                candidate = num;
                count = 1;
            }
        }
        return candidate;
    }
}
// @lc code=end

// [3,2,3] ex:3
// candidate :3 count:1

// [3,2,2,3,3] ex:3
// candidate:3 count:1