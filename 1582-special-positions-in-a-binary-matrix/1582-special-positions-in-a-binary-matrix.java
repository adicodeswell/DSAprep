class Solution {
    public int numSpecial(int[][] mat) {
        int rowCount[] = new int[mat.length];
        int colCount[] = new int[mat[0].length];

        int ans = 0;
        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                if(mat[i][j] == 1) {
                    rowCount[i]++;
                    colCount[j]++;
                }
            }
        }

        for(int i = 0; i < mat.length; i++) {
            for(int j = 0; j < mat[0].length; j++) {
                if(rowCount[i] == 1 && colCount[j] == 1 && mat[i][j] == 1) {
                    ans++;
                }
            }
            
        }

        return ans;
    }
}