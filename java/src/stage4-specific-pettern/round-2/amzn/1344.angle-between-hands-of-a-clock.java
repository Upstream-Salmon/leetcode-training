/*
 * @lc app=leetcode id=1344 lang=java
 *
 * [1344] Angle Between Hands of a Clock
 */

// @lc code=start
class Solution {
    public double angleClock(int hour, int minutes) {
        double longSpeedPerMin = 360 / 60.0;
        double shortSpeedPerHour = 360 / 12.0;
        double shortSpeedPerMin = shortSpeedPerHour / 60.0;

        hour = hour % 12;
        double longAngle = longSpeedPerMin * minutes;
        double shortAngle = shortSpeedPerHour * hour + shortSpeedPerMin * minutes;

        double diff = Math.abs(shortAngle - longAngle);
        return Math.min(diff, 360 - diff);
    }
}
// @lc code=end

