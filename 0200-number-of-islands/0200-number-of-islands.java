class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];
        int count = 0;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {

                if (!vis[row][col] && grid[row][col] == '1') {
                    dfs(row, col, grid, vis);
                    count++;
                }
            }
        }

        return count;
    }

    private void dfs(int row, int col, char[][] grid,
                     boolean[][] vis) {

        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length) {
            return;
        }

        if (vis[row][col] || grid[row][col] == '0') {
            return;
        }

        vis[row][col] = true;

        dfs(row - 1, col, grid, vis);
        dfs(row + 1, col, grid, vis);
        dfs(row, col - 1, grid, vis);
        dfs(row, col + 1, grid, vis);
    }
}