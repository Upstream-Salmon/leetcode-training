/**
 * Definition of Interval: public class Interval { public int start, end; public Interval(int start,
 * int end) { this.start = start; this.end = end; } }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        for (int i = 1; i < intervals.size(); i++) {
            int currSt = intervals.get(i).start;
            int prevEnd = intervals.get(i - 1).end;
            if (currSt < prevEnd) {
                return false;
            }
        }
        return true;
    }
}

// [(0, 1), (1, 3), (2, 4)]
// i : 1 currSt 1 prevEnd 1
// i : 2 currSt 2 ,prevEnd 3 // return false;

// [(0, 1), (1, 2)]

// i : 1 currSt 1, prevEnd 1 // return true;
