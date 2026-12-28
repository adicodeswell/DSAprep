class Solution {
    int count = 0;
    public int countArrangement(int n) {
        boolean visited[] = new boolean[n+1];
        Arrays.fill(visited, false);

        solve(1, visited, n);

        return count;
    }

    public void solve(int idx, boolean[] visited, int n) {
        if(idx > n) {
            count++;
            return;
        }

        //check visited or not
        for(int i = 1; i < n+1; i++) {
            if(!visited[i] && (i%idx == 0 || idx%i == 0)) {
                visited[i] = true;
                solve(idx+1, visited, n);
                visited[i] = false; // this is the backtracking step
            }
        }

        return;
    }
}