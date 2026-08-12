/*
 * @lc app=leetcode id=881 lang=java
 *
 * [881] Boats to Save People
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n = people.length;
        int left = 0, right = n - 1, boats = 0;
        while (left <= right) {
            int currWeight = people[right];
            if (currWeight + people[left] <= limit) {
                currWeight += people[left];
                left++;
            }
            boats++;
            right--;
        }
        return boats;
    }
}
// @lc code=end

