class Solution {

    public int reverseNumber(int n) {
        int reverse = 0;
        while(n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n /= 10;
        }
        return reverse;
    }

     public static boolean isPrime(int n) {
        // 0, 1, and negative numbers are not prime
        if (n <= 1) {
            return false;
        }
        // 2 is the only even prime number
        if (n == 2) {
            return true;
        }
        // Eliminate all other even numbers
        if (n % 2 == 0) {
            return false;
        }
        // Check odd divisors up to the square root of n
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public int sumOfPrimesInRange(int n) {
        int rev = reverseNumber(n);
        int start = Math.min(n, rev);
        int end = Math.max(n, rev);
        int sum = 0;
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                sum += i;
            }
        }
        return sum;
    }
}