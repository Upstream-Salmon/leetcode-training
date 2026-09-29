/*
 * @lc app=leetcode id=1344 lang=java
 *
 * [1344] Angle Between Hands of a Clock
 */

// @lc code=start
class Solution {
    public double angleClock(int hour, int minutes) {
        hour %= 12;
        double longSpeed = 360 / 60.0;
        double shortSpeedByHour = 360 / 12.0;
        double shortSpeedByMin = shortSpeedByHour / 60.0;
        double longAngle = minutes * longSpeed;
        double shortAngle = hour * shortSpeedByHour + minutes * shortSpeedByMin;
        double diff = Math.abs(shortAngle - longAngle);
        return Math.min(diff, 360 - diff);
    }
}
// @lc code=end

