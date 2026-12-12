class Solution {
    int grid[][];
    public int[][] floodFill(int[][] grid, int sr, int sc, int color) {
        boolean visited[][] = new boolean[grid.length][grid[0].length];
        int ogColor = grid[sr][sc];
        dfs(sr, sc, grid, visited, ogColor, color);

        return grid;
    }

    private void dfs(int row, int col, int[][] grid,
                     boolean[][] vis, int ogColor, int color) {

        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length) {
            return;
        }

        if (vis[row][col] || grid[row][col] != ogColor) {
            return;
        }

        vis[row][col] = true;
        grid[row][col] = color;

        dfs(row - 1, col, grid, vis, ogColor, color);
        dfs(row + 1, col, grid, vis, ogColor, color);
        dfs(row, col - 1, grid, vis, ogColor, color);
        dfs(row, col + 1, grid, vis, ogColor, color);

    }
}