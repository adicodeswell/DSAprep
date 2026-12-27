class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum3(int k, int n) {
        res = new ArrayList<>();
        solve(n, 1, k, new ArrayList<>());

        return res;
    }

    public void solve(int target, int num, int k, List<Integer> path) {
        // base
        if(target == 0 && path.size() == k) {
            res.add(new ArrayList<>(path));
            return;
        }
        if(num > 9) return;

        // pick
        path.add(num);
        solve(target - num, num+1, k, path);
        path.remove(path.size() - 1);

        // not pick
        solve(target, num+1, k, path);

    } 
}
// every number can be taken or not
// if target becomes 0 and k == 0 (path.length == k) then that is a solution

// can't go beyond 9