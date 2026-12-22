class Solution {
    public int trailingZeroes(int n) {
        return countFive(n);
    }

    public int countFive(int n) {
        if(n == 0) {
            return 0;
        }

        int count = 0;
        int num = n;
        while(num%5 == 0) {
            count++;
            num/=5;
        }

        return count + countFive(n-1);
    }
}