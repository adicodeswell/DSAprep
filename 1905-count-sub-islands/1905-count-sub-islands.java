class Solution {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int cnt = 0;
        boolean visited[][] = new boolean[grid2.length][grid2[0].length];

        for (int i = 0; i < grid2.length; i++) {
            for (int j = 0; j < grid2[0].length; j++) {
                // visiting all the land cells from the boundary only
                if (!visited[i][j] && grid2[i][j] == 1) {
                    if(dfs(i, j, grid1, grid2, visited))
                        cnt++;
                }
            }
        }

        return cnt;
    }

    private boolean dfs(int row, int col, int[][] grid1,
                        int[][] grid2, boolean[][] vis) {

        if (row < 0 || row >= grid2.length ||
            col < 0 || col >= grid2[0].length) {
            return true;
        }

        if (vis[row][col] || grid2[row][col] == 0) {
            return true;
        }

        vis[row][col] = true;

        boolean valid = true;

        if (grid1[row][col] == 0) {
            valid = false;
        }

        boolean up = dfs(row - 1, col, grid1, grid2, vis);
        boolean down = dfs(row + 1, col, grid1, grid2, vis);
        boolean left = dfs(row, col - 1, grid1, grid2, vis);
        boolean right = dfs(row, col + 1, grid1, grid2, vis);

        return valid && up && down && left && right;
    }
}