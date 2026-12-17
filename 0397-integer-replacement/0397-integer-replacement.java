class Solution {
    HashMap<Long, Integer> memo = new HashMap<>();

    public int solve(long n) {
        if(n == 1) return 0;

        if(memo.containsKey(n)) {
            return memo.get(n);
        }

        int ans;

        if(n % 2 == 0) {
            ans = 1 + solve(n / 2);
        } else {
            int option1 = solve(n - 1);
            int option2 = solve(n + 1);

            ans = 1 + Math.min(option1, option2);
        }

        memo.put(n, ans);

        return ans;
    }

    public int integerReplacement(int n) {
        return solve(n);
    }
}