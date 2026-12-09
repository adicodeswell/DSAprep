class Solution {
    public String longestDiverseString(int a, int b, int c) {
        StringBuilder sb = new StringBuilder();

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(y[1], x[1])
        );

        if(a > 0) pq.offer(new int[]{'a', a});
        if(b > 0) pq.offer(new int[]{'b', b});
        if(c > 0) pq.offer(new int[]{'c', c});

        while(!pq.isEmpty()) {
            int[] curr = pq.poll();

            char ch = (char) curr[0];
            int n = sb.length();

            // adding ch creates three consecutive characters or not
            if(n >= 2 && sb.charAt(n - 1) == ch && sb.charAt(n - 2) == ch) {

                if(pq.isEmpty()) {
                    break;
                }

                int[] next = pq.poll();

                sb.append((char) next[0]);
                next[1]--;

                if(next[1] > 0) {
                    pq.offer(next);
                }

                pq.offer(curr);

            } else {
                sb.append(ch);
                curr[1]--;

                if(curr[1] > 0) {
                    pq.offer(curr);
                }
            }
        }

        return sb.toString();
    }
}