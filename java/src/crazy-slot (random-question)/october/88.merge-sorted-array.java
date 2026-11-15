/*
 * @lc app=leetcode id=88 lang=java
 *
 * [88] Merge Sorted Array
 */

// @lc code=start
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int read1 = m - 1, read2 = n - 1, write = nums1.length - 1;
        while (read1 >= 0 && read2 >= 0) {
            if (nums1[read1] >= nums2[read2]) {
                nums1[write--] = nums1[read1--];
            } else {
                nums1[write--] = nums2[read2--];
            }
        }
        while (read2 >= 0) {
            nums1[write--] = nums2[read2--];
        }
    }
}
// @lc code=end

// [2,5,0,0] , [1,3] m = 2, n = 2
// read1 = 1, read2 = 1, write = 3
// 5 > 3 [2,5,0,5] read1 = 0, read2 = 1, write = 2

// nums1[read1] = 2, nums2[read2] = 3
// [2,5,3,5] read1 = 0, read2 = 0, write = 1

// nums1[read1] = 2, nums2[read2] = 1
// [2,2,3,5] read1 = -1, read2 = 0, write = 0

// [1,2,3,5]
