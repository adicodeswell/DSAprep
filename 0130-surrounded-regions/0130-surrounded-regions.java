// class Solution {
//     public void solve(char[][] board) {
        
//     }
// }

class Solution {
    public void solve(char[][] grid) {
        int ans = 0;
        boolean visited[][] = new boolean[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                // visiting all the land cells from the boundary only
                if (i == 0 || i == grid.length - 1 ||
                        j == 0 || j == grid[0].length - 1) {

                    if (!visited[i][j] && grid[i][j] == 'O') {
                        dfs(i, j, grid, visited);
                    }
                }
            }
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (!visited[i][j] && grid[i][j] == 'O') {
                    grid[i][j] = 'X';
                }
            }
        }
    }

    private void dfs(int row, int col, char[][] grid,
            boolean[][] vis) {

        // Check boundaries
        if (row < 0 || row >= grid.length ||
                col < 0 || col >= grid[0].length) {
            return;
        }

        // Check visited cells and water
        if (vis[row][col] || grid[row][col] == 'X') {
            return;
        }

        vis[row][col] = true;

        dfs(row - 1, col, grid, vis);
        dfs(row + 1, col, grid, vis);
        dfs(row, col - 1, grid, vis);
        dfs(row, col + 1, grid, vis);
    }
}