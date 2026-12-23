class Solution {

    public int reverse(int n) {
        int reverse_num = 0;
        while(n != 0) {
            int digit = n % 10;
            reverse_num = reverse_num * 10 + digit;
            n = n / 10;
        }
        return reverse_num;
    }

    public int mirrorDistance(int n) {
        return Math.abs(n - reverse(n));
    }
}