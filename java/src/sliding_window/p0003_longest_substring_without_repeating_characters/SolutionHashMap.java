package sliding_window.p_0003_longest_substring_without_repeating_characters;

import java.util.Map;
import java.util.HashMap;

public class SolutionHashMap {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxLength = 0;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            left = Math.max(left, map.getOrDefault(c, -1) + 1);
            map.put(c, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
