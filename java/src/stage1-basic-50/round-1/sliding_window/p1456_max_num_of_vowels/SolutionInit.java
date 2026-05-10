package sliding_window.p1456_max_num_of_vowels;

public class SolutionInit {
    public int maxVowels(String s, int k) {
        if (s == null || s.length() == 0)
            return 0;
        int count = 0;
        boolean[] isVowel = new boolean[128];
        for (char c : "aeiou".toCharArray())
            isVowel[c] = true;

        char[] chars = s.toCharArray();
        for (int i = 0; i < k; i++) {
            if (isVowel[chars[i]])
                count++;
        }
        int maxVowels = count;
        if (maxVowels == k)
            return maxVowels;
        for (int i = k; i < s.length(); i++) {
            if (isVowel[chars[i]])
                count++;
            if (isVowel[chars[i - k]])
                count--;
            maxVowels = Math.max(maxVowels, count);
            if (maxVowels == k)
                return maxVowels;
        }
        return maxVowels;
    }
}
