package array_hash.p0217_contains_duplicate;

import java.util.Set;
import java.util.HashSet;

public class SolutionV2 {
    public boolean containsDuplicate(int[] nums) {
        if (nums == null || nums.length <= 1)
            return false;
        Set<Integer> set = new HashSet<>(nums.length);
        for (int num : nums) {
            boolean result = set.add(num);
            if (!result)
                return true;
        }
        return false;
    }
}
