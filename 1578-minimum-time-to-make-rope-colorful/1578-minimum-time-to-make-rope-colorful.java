class Solution {
    public int minCost(String colors, int[] neededTime) {
        if(colors.length() == 1) return 0;
        int i = 0;
        int j = 1;
        int ans = 0;

        while(i < colors.length() && j < colors.length()) {
            if(colors.charAt(i) == colors.charAt(j)) {
                if(neededTime[i] < neededTime[j]) {
                    ans += neededTime[i];
                    i = j; // not i++ 
                    j++;
                } else {
                    ans += neededTime[j];
                    j++;
                    // i++ we are not doing this
                }
                
            } else {
                i = j; // not i++
                j++;
            }
        }

        return ans;
    }
}