class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) return s;

        char grid[][] = new char[numRows][s.length()];
        int idx = 0;

        int i = 0;
        int j = 0;

        while (idx < s.length()) {
            if (i == 0) {
                // Move vertically down
                while (i < numRows && idx < s.length()) {
                    grid[i][j] = s.charAt(idx);
                    idx++;
                    i++;
                }

                j++;
                i -= 2;
            } else {
                // Move diagonally up
                while (i > 0 && idx < s.length()) {
                    grid[i][j] = s.charAt(idx);
                    i--;
                    j++;
                    idx++;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (i = 0; i < numRows; i++) {
            for (j = 0; j < s.length(); j++) {
                if (grid[i][j] != '\0') {
                    sb.append(grid[i][j]);
                }
            }
        }

        return sb.toString();
    }
}