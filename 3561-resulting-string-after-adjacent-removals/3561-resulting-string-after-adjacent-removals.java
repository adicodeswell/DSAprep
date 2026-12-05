class Solution {
    public String resultingString(String s) {
        Stack<Character> sc = new Stack<>();

        for(char c: s.toCharArray()) {
            if(sc.isEmpty()) sc.push(c);
            else if(Math.abs(sc.peek() - c) == 1 || Math.abs(sc.peek() - c) == 25) {
                sc.pop();
            } else {
                sc.push(c);
            }
        }


        StringBuilder ans = new StringBuilder();
        if(sc.isEmpty()) return ans.toString();

        while(!sc.isEmpty()) {
            ans.append(sc.pop());
        }
 
        return ans.reverse().toString();
    }
}