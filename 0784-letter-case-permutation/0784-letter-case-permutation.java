class Solution {

    List<String> result = new ArrayList<>();

    public List<String> letterCasePermutation(String s) {
        solve(s, 0, new StringBuilder());
        return result;
    }

    private void solve(String s, int idx, StringBuilder output) {

        if (idx == s.length()) {
            result.add(output.toString());
            return;
        }

        char ch = s.charAt(idx);

        if (Character.isLetter(ch)) {

            output.append(Character.toLowerCase(ch));
            solve(s, idx + 1, output);
            output.deleteCharAt(output.length() - 1);

            output.append(Character.toUpperCase(ch));
            solve(s, idx + 1, output);
            output.deleteCharAt(output.length() - 1);

        } else {
            output.append(ch);
            solve(s, idx + 1, output);
            output.deleteCharAt(output.length() - 1);
        }
    }
}
