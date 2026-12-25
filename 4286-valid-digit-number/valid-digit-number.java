class Solution {
    public boolean validDigit(int n, int x) {
        if (n == 0) {
            return false;
        }

        int temp = n;
        boolean hasX = false;
        while (temp > 0) {
            if (temp % 10 == x) {
                hasX = true;
            }
            temp /= 10;
        }

        int firstDigit = n;
        while (firstDigit >= 10) {
            firstDigit /= 10;
        }

        return hasX && firstDigit != x;
    }
}