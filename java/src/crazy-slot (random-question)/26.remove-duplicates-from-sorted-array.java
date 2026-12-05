/*
 * @lc app=leetcode id=26 lang=java
 *
 * [26] Remove Duplicates from Sorted Array
 */

// @lc code=start
class Solution {
    public int removeDuplicates(int[] nums) {
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            if (read > 0 && nums[read] == nums[read - 1]) {
                continue;
            }
            nums[write++] = nums[read];
        }
        return write;
    }
}
// @lc code=end

// [1,2,3,3] ex:3
// read:0, write:0
// read:1, write:1
// read:2, write:2
// read:3, write:2
// return 3

// [1] ex:1
// read:0, write:0
// return 1;