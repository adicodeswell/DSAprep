class Solution {
    int len;
    List<List<Integer>> arr;
    public List<List<Integer>> subsets(int[] nums) {
        len = nums.length;
        arr = new ArrayList<>();
        List<Integer> num = new ArrayList<>();

        solve(num, 0, nums);

        return arr;
    }

    public void solve(List<Integer> num, int index, int[] nums) {
        if(index == len) {
            arr.add(new ArrayList<>(num));
            return;
        }

        // take 
        num.add(nums[index]);
        solve(num, index+1, nums);
        num.remove(num.size() - 1);

        // don't take
        solve(num, index+1, nums);
        return;

    }
}