class Solution {
    public long countCommas(long n) {
        long total = 0;
        for (long p = 1000; p <= n; p *= 1000) {
            total += n - p + 1;
        }
        return total;
    }
}