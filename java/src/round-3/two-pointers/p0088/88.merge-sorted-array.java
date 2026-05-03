/*
 * @lc app=leetcode id=88 lang=java
 *
 * [88] Merge Sorted Array
 */

// @lc code=start
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if (nums1 == null || nums2 == null || nums1.length == 0)
            return;
        int write = nums1.length - 1;
        int read1 = m - 1;
        int read2 = n - 1;
        while (read1 >= 0 && read2 >= 0) {
            if (nums1[read1] >= nums2[read2]) {
                nums1[write--] = nums1[read1--];
            } else {
                nums1[write--] = nums2[read2--];
            }
        }
        if (read2 >= 0) {
            System.arraycopy(nums2, 0, nums1, 0, read2 + 1);
        }
    }
}
// @lc code=end

