import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Definition of Interval: public class Interval { public int start, end; public Interval(int start,
 * int end) { this.start = start; this.end = end; } }
 */

class Solution {
    private static class Interval {
        public int start, end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public boolean canAttendMeetings(List<Interval> intervals) {
        if (intervals == null || intervals.size() <= 1)
            return true;
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        for (int i = 1; i < intervals.size(); i++) {
            Interval prev = intervals.get(i - 1);
            Interval curr = intervals.get(i);
            if (prev.end > curr.start) {
                return false;
            }
        }
        return true;
    }
}
