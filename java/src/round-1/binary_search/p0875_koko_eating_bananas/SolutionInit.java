package binary_search.p0875_koko_eating_bananas;

public class SolutionInit {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        int ans = right;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long totalHour = 0;
            for (int pile : piles) {
                totalHour += ((long) pile + mid - 1) / mid;
            }

            if (totalHour <= h) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
