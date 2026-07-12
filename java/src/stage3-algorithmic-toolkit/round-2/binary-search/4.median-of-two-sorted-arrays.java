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
        int left = 0, right = n1;
        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = (n1 + n2 + 1) / 2 - i;
            int leftA = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int rightA = (i == n1) ? Integer.MAX_VALUE : nums1[i];
            int leftB = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int rightB = (j == n2) ? Integer.MAX_VALUE : nums2[j];
            if (leftA <= rightB && leftB <= rightA) {
                if ((n1 + n2) % 2 == 0) {
                    return (Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;
                } else {
                    return Math.max(leftA, leftB);
                }
            } else if (leftA > rightB) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }
        return -1;
    }
}
// @lc code=end

