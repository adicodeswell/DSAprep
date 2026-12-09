class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length, ans = 0;

        for (int left = 0; left < n; ++left) {
            int curSum = 0;  
            for (int right = left; right < n; ++right) {
                curSum += arr[right];
                if((right - left + 1) % 2 == 1) {
                    ans += curSum;
                } else {
                    // nothing
                    ans += 0;
                }
            }
        }
        return ans;
    }
}