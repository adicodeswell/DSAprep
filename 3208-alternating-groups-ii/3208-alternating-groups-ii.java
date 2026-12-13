class Solution {
    public int numberOfAlternatingGroups(int[] colors, int k) {
        int n = colors.length;
        int count = 0;
        int i = 0, j = 0;

        while (j < n + k - 1) {
            // reset i = j if two colors are same
            if (j > 0 && colors[j % n] == colors[(j - 1) % n]) {
                i = j;
            }
            
            // increament count if window size reaches 
            if (j - i + 1 >= k) {
                count++;
            }

            j++;
        }

        return count;
    }
}