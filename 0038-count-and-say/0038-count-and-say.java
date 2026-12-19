class Solution {
    public String countAndSay(int n) {
        StringBuilder sb = new StringBuilder();
        sb.append('1');
        return solve(n, sb);

    }

    public String solve(int n, StringBuilder sb) {

        if(n == 1) return sb.toString();

        StringBuilder ans = new StringBuilder();
        
        for(int i = 0; i < sb.length(); i++) {
            int count = 1;
            char num = sb.charAt(i);
            while((i+1) < sb.length() && sb.charAt(i+1) == num) {
                count++;
                i++;
            }
            ans.append(count);
            ans.append(num);
        }

        
        return solve(n-1, ans);
    }
}