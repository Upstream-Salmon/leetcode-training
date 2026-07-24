/*
 * @lc app=leetcode id=4 lang=java
 *
 * [4] Median of Two Sorted Arrays
 */

// @lc code=start
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length, n2 = nums2.length;
        if (n1 > n2) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int halfLen = (n1 + n2) / 2, left = 0, right = n1;
        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = halfLen - i;
            int left1Max = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int right1Min = (i == n1) ? Integer.MAX_VALUE : nums1[i];
            int left2Max = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int right2Min = (j == n2) ? Integer.MAX_VALUE : nums2[j];
            if (left1Max <= right2Min && left2Max <= right1Min) {
                if ((n1 + n2) % 2 == 0) {
                    return (Math.max(left1Max, left2Max) + Math.min(right1Min, right2Min)) / 2.0;
                } else {
                    return Math.min(right1Min, right2Min);
                }
            } else if (left1Max > right2Min) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }
        return 0.0;
    }
}
// @lc code=end

