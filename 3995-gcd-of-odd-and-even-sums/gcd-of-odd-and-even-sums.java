class Solution {
    public int gcdOfOddEvenSums(int n) {
        long sumOdd = (long) n * n;
        long sumEven = (long) n * (n + 1);
        
    //Find the GCD of these sums (odd,even)
        while (sumOdd != 0) {
            long temp = sumOdd;
            sumOdd = sumEven % sumOdd;
            sumEven = temp;
        }
        return (int) sumEven;
    }
}





