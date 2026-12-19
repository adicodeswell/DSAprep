class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        int pre[] = new int[n];
        int suf[] = new int[n + 1];

        long sum1 = 0;
        long sum2 = 0;

        for(int i = 0; i < n; i++) {
            sum1 += nums[i];
            pre[i] = (int)(sum1 / (i + 1));
        }

        for(int i = n - 1; i >= 0; i--) {
            sum2 += nums[i];
            suf[i] = (int)(sum2 / (n - i));
        }

        int min = Integer.MAX_VALUE;
        int ans = 0;

        for(int i = 0; i < n; i++) {
            int diff = Math.abs(pre[i] - suf[i + 1]);

            if(diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}