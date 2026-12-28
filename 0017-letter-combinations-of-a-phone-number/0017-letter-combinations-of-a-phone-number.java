class Solution {
    List<String> res;
    public List<String> letterCombinations(String digits) {
        res = new ArrayList<>();

        Map<Character, String> map = new HashMap<>();

        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        solve(0, digits, new StringBuilder(), map);
        return res;
    }

    public void solve(int idx, String s, StringBuilder sb, Map<Character, String> map) {
        if(idx == s.length()) {
            res.add(sb.toString());
            return;
        }

        // function call and backtracking
        String v = map.get(s.charAt(idx));
        for(char c: v.toCharArray()) {
            sb.append(c);
            solve(idx+1, s, sb, map);
            // backtrack
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}