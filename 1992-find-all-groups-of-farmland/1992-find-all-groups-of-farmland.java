class Solution {
    int r1, c1, r2, c2;

    public int[][] findFarmland(int[][] land) {
        boolean[][] visited = new boolean[land.length][land[0].length];

        ArrayList<int[]> ans = new ArrayList<>();

        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {

                if (!visited[i][j] && land[i][j] == 1) {
                    r1 = Integer.MAX_VALUE;
                    c1 = Integer.MAX_VALUE;
                    r2 = Integer.MIN_VALUE;
                    c2 = Integer.MIN_VALUE;

                    dfs(i, j, land, visited);

                    ans.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    private void dfs(int row, int col, int[][] grid,
                     boolean[][] vis) {

        // Check boundaries
        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length) {
            return;
        }

        // Check visited cells and non-farmland
        if (vis[row][col] || grid[row][col] == 0) {
            return;
        }

        r1 = Math.min(r1, row);
        c1 = Math.min(c1, col);

        r2 = Math.max(r2, row);
        c2 = Math.max(c2, col);

        vis[row][col] = true;

        dfs(row - 1, col, grid, vis);
        dfs(row + 1, col, grid, vis);
        dfs(row, col - 1, grid, vis);
        dfs(row, col + 1, grid, vis);
    }
}