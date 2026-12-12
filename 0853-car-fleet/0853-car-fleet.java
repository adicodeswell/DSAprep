class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int pair[][] = new int[position.length][2];

        for(int i = 0; i < position.length; i++) {
            pair[i][0] = position[i];
            pair[i][1] = speed[i];
        }
        // sort on the basis of position in descending order [(10,speed), (8, _),...]
        Arrays.sort(pair, (a,b) -> Integer.compare(b[0], a[0])); // descending

        // ab kya ?
        // calculate the time it takes to reach the end(target)

        Stack<Double> stack = new Stack<>();
        for(int[] p: pair) {
            // push the time to reach in the stack
            stack.push((double)(target-p[0])/p[1]);

            // if stack size >= 2 and stack top is less than stack just bellow top
            // then it means stack top takes less time
            // and we have sorted the position in des which means stack top comes 
            // before stack (top 2), so eventually stack top will catch up (that's why delete that we don't need it)
            if(stack.size() >= 2 && stack.peek() <= stack.get(stack.size() - 2)) {
                stack.pop();
            }
        }

        // at the end the stack size will be equal to fleet size
        return stack.size();
    }
}