/*
 * @lc app=leetcode id=410 lang=java
 *
 * [410] Split Array Largest Sum
 */

// @lc code=start
class Solution {
    public int splitArray(int[] nums, int k) {
        int left = 0, right = 0;
        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }
        int minTotalOfGrp = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int grpCnt = 1, currSum = 0;
            for (int num : nums) {
                if (currSum + num > mid) {
                    currSum = num;
                    grpCnt++;
                } else {
                    currSum += num;
                }
            }
            if (grpCnt <= k) {
                minTotalOfGrp = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return minTotalOfGrp;
    }
}
// @lc code=end

// [5,8,10] k:2 ex:13
// left:13, right:12
// minTotalGrp : 13
// mid : 16
// grpCnt: 2
// currSum: 0
// mid : 12
// grpCnt:3
// currSum:8
// mid : 14
// grpCnt : 2
// cuurSum:0
// mid:13
// grpCnt: 2
// currSum: 0