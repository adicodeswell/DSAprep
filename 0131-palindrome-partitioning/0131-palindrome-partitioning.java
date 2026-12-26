class Solution {
    List<List<String>> ans;
    public List<List<String>> partition(String s) {
        ans = new ArrayList<>();
        List<String> sb = new ArrayList<>();
        solve(s, sb, 0);

        return ans;
    }

    public void solve(String s, List<String> sb, int idx) {
        // base case
        if(idx >= s.length()) {
            ans.add(new ArrayList<>(sb));
            return;
        }

        for(int i = idx; i < s.length(); i++) {
            if(isPalindrome(s, idx, i)) {
                sb.add(s.substring(idx, i+1));
                solve(s, sb, i+1);
                sb.remove(sb.size() - 1);
            }
        }

        return;
    }

    public boolean isPalindrome(String s, int a, int b) {
        int i = a;
        int j = b;

        while(i <= j) {
            if(s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}