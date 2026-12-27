class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        res = new ArrayList<>();

        solve(0, target, new ArrayList<>(), candidates);

        return res;
    }

    public void solve(int idx, int target, List<Integer> path, int candidates[]) {
        if(target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        if(target < 0 || idx == candidates.length) return;

        // pick
        path.add(candidates[idx]);
        solve(idx, target - candidates[idx], path, candidates);
        path.remove(path.size() - 1);
        
        // not pick
        solve(idx+1, target, path, candidates);

    }
}