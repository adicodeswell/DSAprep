class Solution {
    public int trailingZeroes(int n) {
        return Math.min(countFive(n), countTwo(n));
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

    public int countTwo(int n) {
        if(n == 0) {
            return 0;
        }

        int count = 0;
        int num = n;
        while(num%2 == 0) {
            count++;
            num/=2;
        }

        return count + countTwo(n-1);
    }
}