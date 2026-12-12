class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder ans = new StringBuilder();

        int i = 0;
        for(int sp: spaces) {
            while(sp != i) {
                ans.append(s.charAt(i));
                i++;
            }
            if(sp == i) {
                ans.append(' ');
                ans.append(s.charAt(i));
                i++;
            }
        }

        while(i < s.length()) {
            ans.append(s.charAt(i));
            i++;
        }

        return ans.toString();
    }
}