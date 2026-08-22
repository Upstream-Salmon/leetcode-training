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
        int left = 0, right = people.length - 1;
        int boats = 0;
        while (left <= right) {
            int currWeight = 0;
            currWeight += people[right--];
            if (currWeight + people[left] <= limit) {
                currWeight += people[left++];
            }
            boats++;
        }
        return boats;
    }
}
// @lc code=end

