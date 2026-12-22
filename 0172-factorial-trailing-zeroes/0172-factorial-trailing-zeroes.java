class Solution {
    public int trailingZeroes(int n) {
        return countFive(n);
    }

    public int countFive(int n) {
        if(n == 0) {
            return 0;
        }


        return n/5 + countFive(n/5);
    }
}