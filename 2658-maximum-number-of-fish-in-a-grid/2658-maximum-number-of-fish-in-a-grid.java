class Solution {
    public int findMaxFish(int[][] grid) {
        boolean visited[][] = new boolean[grid.length][grid[0].length];
        int maxFish = 0;
        int fish = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(!visited[i][j] && grid[i][j] != 0) {
                    fish = dfs(i, j, grid, visited);
                    maxFish = Math.max(fish, maxFish);
                } 
            }
        }

        return maxFish;
    }

    private int dfs(int row, int col, int[][] grid,
                     boolean[][] vis) {

        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length) {
            return 0;
        }

        if (vis[row][col] || grid[row][col] == 0) {
            return 0;
        }

        vis[row][col] = true;
        int fish = grid[row][col];

        fish += dfs(row - 1, col, grid, vis);
        fish += dfs(row + 1, col, grid, vis);
        fish += dfs(row, col - 1, grid, vis);
        fish += dfs(row, col + 1, grid, vis);

        return fish;
    }
}