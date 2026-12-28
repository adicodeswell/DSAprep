class Solution {
    List<List<Integer>> ans;

    public List<List<Integer>> findSubsequences(int[] nums) {
        ans = new ArrayList<>();

        solve(0, new ArrayList<>(), nums);
        return ans;
    }

    private void solve(int idx, List<Integer> path, int[] nums) {
        if (path.size() >= 2) {
            ans.add(new ArrayList<>(path));
        }

        boolean[] used = new boolean[201]; // this thing is wired I was not able to think this

        for (int i = idx; i < nums.length; i++) {
            if (used[nums[i] + 100]) continue;

            if (!path.isEmpty() && nums[i] < path.get(path.size() - 1))
                continue;

            used[nums[i] + 100] = true;

            path.add(nums[i]);
            solve(i + 1, path, nums);
            path.remove(path.size() - 1);
        }
    }
}