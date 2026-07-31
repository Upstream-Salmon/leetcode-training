/*
 * @lc app=leetcode id=4 lang=java
 *
 * [4] Median of Two Sorted Arrays
 */

// @lc code=start
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int len1 = nums1.length, len2 = nums2.length;
        if (len2 < len1) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int half = (len1 + len2) / 2;
        int left = 0, right = len1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int leftMax1 = (mid == 0) ? Integer.MIN_VALUE : nums1[mid - 1];
            int leftMax2 = (half - mid) == 0 ? Integer.MIN_VALUE : nums2[half - mid - 1];
            int rightMin1 = (mid == len1) ? Integer.MAX_VALUE : nums1[mid];
            int rightMin2 = (half - mid) == len2 ? Integer.MAX_VALUE : nums2[half - mid];
            if (leftMax1 <= rightMin2 && leftMax2 <= rightMin1) {
                if ((len1 + len2) % 2 == 0) {
                    return (Math.max(leftMax1, leftMax2) + Math.min(rightMin1, rightMin2)) / 2.0;
                } else {
                    return Math.min(rightMin1, rightMin2);
                }
            } else if (leftMax1 > rightMin2) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
// @lc code=end

