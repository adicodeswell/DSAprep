class Solution {
    public int longestSubarray(int[] nums) {
        int max = 1;
        int count = 1;
        int drops = 0;
        int pos = -1;

        int i = 0, j = 1;

        while (j < nums.length) {

            if (nums[j] < nums[j - 1]) {
                drops++;
                pos = j;
            }

            count++;

            while (drops > 1) {
                if (nums[i] > nums[i + 1]) {
                    drops--;
                }

                count--;
                i++;
            }

            while (drops == 1) {

                boolean left = pos - 1 == i ||
                               nums[pos - 2] <= nums[pos];

                boolean right = pos == j ||
                                nums[pos - 1] <= nums[pos + 1];

                if (left || right) {
                    // either replacement is valid then this window is valid and we
                    // stop shrinking
                    break;
                }

                if (nums[i] > nums[i + 1]) {
                    drops--;
                }

                count--;
                i++;
            }

            max = Math.max(max, count);
            j++;
        }

        return max;
    }
}