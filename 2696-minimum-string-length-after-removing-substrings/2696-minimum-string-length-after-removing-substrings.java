class Solution {
    public int minLength(String s) {
        Stack<Character> stack = new Stack<>();

        for(char c: s.toCharArray()) {
            stack.push(c);
            if(stack.size() >= 2 && 
            (stack.peek() == 'B' && stack.get(stack.size() - 2) == 'A' || stack.peek() == 'D' && stack.get(stack.size() - 2) == 'C')) {
                stack.pop();
                stack.pop();
            }
        }

        return stack.size();
    }
}