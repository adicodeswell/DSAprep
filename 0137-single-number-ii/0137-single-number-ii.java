class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);

        int i = 0;
        int j = 1;
        int k = 2;
        if(nums.length == 1) return nums[0];

        if(nums[0] != nums[1]) return nums[0];
        if(nums[nums.length - 1] != nums[nums.length - 2]) return nums[nums.length - 1];

        while(k < nums.length) {
            if(nums[i] != nums[j] && nums[j] != nums[k]) {
                return nums[j];
            }
            i++;
            j++;
            k++;
        }
        return -1;
    }
}