class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            max1 = Math.max(max1, Math.abs(nums[i]));
        }

        for(int i = 0; i < nums.length; i++) {
            if(count == 0 && Math.abs(nums[i]) == max1) {
                count++;
                continue;
            } 
            max2 = Math.max(max2, Math.abs(nums[i]));
        }

        return max1*max2*100000;
    }
}