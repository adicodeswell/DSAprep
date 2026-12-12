class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        boolean visited[][] = new boolean[grid.length][grid[0].length];
        int maxArea = 0;
        int area = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(!visited[i][j] && grid[i][j] == 1) {
                    area = dfs(i, j, grid, visited);
                    maxArea = Math.max(area, maxArea);
                } 
            }
        }

        return maxArea;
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
        int area = 1;

        area += dfs(row - 1, col, grid, vis);
        area += dfs(row + 1, col, grid, vis);
        area += dfs(row, col - 1, grid, vis);
        area += dfs(row, col + 1, grid, vis);

        return area;
    }
}