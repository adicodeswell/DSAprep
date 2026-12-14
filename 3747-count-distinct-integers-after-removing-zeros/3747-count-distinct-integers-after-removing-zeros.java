class Solution {
    public long countDistinct(long n) {
        return n - countZeros(n);
    }

    private long countZeros(long n) {
        if(n < 10) {
            return 0;
        }

        long prefix = n / 10;
        long lastDigit = n % 10;

        long count = prefix + 9 * countZeros(prefix);

        if(Long.toString(prefix).contains("0")) {
            count -= 9 - lastDigit;
        }

        return count;
    }
}