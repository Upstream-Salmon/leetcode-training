package sliding_window.p0567_permutation_in_string;

import java.util.Arrays;

public class SolutionInit {
    /**
     * Amazon/MS Coding Interview Level Solution Approach: Fixed-size Sliding Window with Frequency
     * Arrays
     */
    public boolean checkInclusion(String s1, String s2) {
        // 1. ガード句（Edge Case Handling）
        // s1がs2より長い場合、順列は絶対に存在しない
        if (s1 == null || s2 == null || s1.length() > s2.length()) {
            return false;
        }

        // 2. 頻度表の初期化
        // プリミティブ配列はHashMapより高速でメモリ効率が良い
        int[] targetCounts = new int[26];
        int[] windowCounts = new int[26];

        // 文字列の各文字へのアクセスを高速化するためにchar配列に変換（実務的な最適化）
        char[] s1Chars = s1.toCharArray();
        char[] s2Chars = s2.toCharArray();

        // 3. s1の頻度をカウント
        for (char c : s1Chars) {
            targetCounts[c - 'a']++;
        }

        // 4. 固定サイズのスライディングウィンドウ
        int windowSize = s1Chars.length;
        for (int i = 0; i < s2Chars.length; i++) {
            // 新しくウィンドウに入る文字を追加
            windowCounts[s2Chars[i] - 'a']++;

            // ウィンドウサイズを超えた場合、左端の文字を追い出す
            if (i >= windowSize) {
                windowCounts[s2Chars[i - windowSize] - 'a']--;
            }

            // 窓が規定のサイズに達している時、頻度表が一致するかチェック
            // Arrays.equals は O(26) の定数時間処理
            if (i >= windowSize - 1) {
                if (Arrays.equals(targetCounts, windowCounts)) {
                    return true;
                }
            }
        }

        return false;
    }
}
