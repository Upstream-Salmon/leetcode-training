package array_hash.p0128_longest_consecutive_sequence;

import java.util.Arrays;

public class SolutionInit {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0)
            return 0;
        Arrays.sort(nums);
        int longestStreak = 1;
        int currentStreak = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                if (nums[i] == nums[i - 1] + 1) {
                    currentStreak++;
                } else {
                    longestStreak = Math.max(currentStreak, longestStreak);
                    currentStreak = 1;
                }
            }
        }
        return Math.max(longestStreak, currentStreak);
    }

    public static void main(String[] args) {
        SolutionInit sol = new SolutionInit();
        int result = sol.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2});
        System.out.println(result);
    }
}
