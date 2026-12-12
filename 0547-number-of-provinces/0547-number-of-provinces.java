class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int provience = 0;
        boolean[] visit = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visit[i]) {
                provience++;
                dfs(i, visit, isConnected);
            }
        }

        return provience;

    }

    // dfs traversal in a graph
    public void dfs(int node, boolean vis[], int[][] isConnected) {
        vis[node] = true;
        for (int i = 0; i < isConnected.length; i++) {
            if (isConnected[node][i] == 1 && !vis[i]) {
                dfs(i, vis, isConnected);
            }
        }
    }
}