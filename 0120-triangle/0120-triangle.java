class Solution {

    Integer[][] memo;

    public int minimumTotal(List<List<Integer>> triangle) {

        int n = triangle.size();
        memo = new Integer[n][n];

        return solve(triangle, 0, 0);
    }

    public int solve(List<List<Integer>> triangle, int i, int j) {

        if(i == triangle.size() - 1) {
            return triangle.get(i).get(j);
        }

        if(memo[i][j] != null) return memo[i][j];

        int option1 = solve(triangle, i + 1, j);
        int option2 = solve(triangle, i + 1, j + 1);

        return memo[i][j] = triangle.get(i).get(j) 
                            + Math.min(option1, option2);
    }
}