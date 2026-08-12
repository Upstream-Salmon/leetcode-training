/*
 * @lc app=leetcode id=1344 lang=java
 *
 * [1344] Angle Between Hands of a Clock
 */

// @lc code=start
class Solution {
    public double angleClock(int hour, int minutes) {
        double anglePerMinByLong = 360 / 60.0;
        double anglePerHour = 360 / 12.0;
        double anglePerMinByShort = anglePerHour / 60.0;

        double hourAngle = (hour % 12) * anglePerHour + minutes * anglePerMinByShort;
        double minutesAngle = minutes * anglePerMinByLong;
        double diff = Math.abs(hourAngle - minutesAngle);
        return Math.min(diff, 360 - diff);
    }
}
// @lc code=end

