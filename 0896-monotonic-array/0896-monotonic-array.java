class Solution {
    public boolean isMonotonic(int[] nums) {
        
        boolean monoInc = true;
        boolean monoDec = true;
        for(int i = 1; i < nums.length; i++) {
            if(nums[i-1] > nums[i]) {
                monoInc = false;
                break;
            }
        }

        for(int i = 1; i < nums.length; i++) {
            if(nums[i-1] < nums[i]) {
                monoDec = false;
                break;
            }
        }

        return (monoInc || monoDec);
    }
}