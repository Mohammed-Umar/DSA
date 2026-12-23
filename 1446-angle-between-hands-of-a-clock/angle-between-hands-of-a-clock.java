class Solution {
    public double angleClock(int hour, int minutes) {
        double angle_minn = minutes * 6;
        double angle_hr = (hour % 12) * 30 + minutes * 0.5;

        double res = Math.abs(angle_hr - angle_minn);

        return Math.min(res, 360 - res);
    }
}