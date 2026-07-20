/*
 * @lc app=leetcode id=989 lang=java
 *
 * [989] Add to Array-Form of Integer
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> res = new ArrayList<>();
        int i = num.length - 1, carry = k;
        while (i >= 0 || carry > 0) {
            if (i >= 0) {
                carry += num[i--];
            }
            res.add(carry % 10);
            carry /= 10;
        }
        Collections.reverse(res);
        return res;
    }
}
// @lc code=end

