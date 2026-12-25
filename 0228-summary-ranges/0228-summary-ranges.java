class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans = new ArrayList<>();
        
        int i = 0;
        int j = 1;
        
        while (i < nums.length) {
            while (j < nums.length && nums[j] == nums[j - 1] + 1) {
                j++;
            }
            
            StringBuilder sb = new StringBuilder();
            sb.append(nums[i]);
            if (j - 1 > i) {
                sb.append("->");
                sb.append(nums[j - 1]);
            }
            ans.add(sb.toString());
            
            i = j;
            j++;
        }
        
        return ans;
    }
}
