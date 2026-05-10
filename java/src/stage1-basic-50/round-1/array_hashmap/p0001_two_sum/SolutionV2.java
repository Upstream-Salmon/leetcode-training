package array_hash.p0001_two_sum;

import java.util.Map;
import java.util.HashMap;

public class SolutionV2 {
    public int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length <= 1)
            return new int[0];
        Map<Integer, Integer> map = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement))
                return new int[] {i, map.get(complement)};
            map.put(nums[i], i);
        }
        return new int[0];
    }
}
