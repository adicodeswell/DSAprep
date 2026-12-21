class Solution {
    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> st = new Stack<>();

        // Left range
        for(int i = 0; i < n; i++) {

            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            if(st.isEmpty()) {
                left[i] = i + 1;
            } else {
                left[i] = i - st.peek();
            }

            st.push(i);
        }

        st.clear();

        // Right range
        for(int i = 0; i < n; i++) {

            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {

                int idx = st.pop();

                right[idx] = i - idx;
            }

            st.push(i);
        }

        while(!st.isEmpty()) {

            int idx = st.pop();

            right[idx] = n - idx;
        }

        long sum = 0;
        int MOD = 1000000007;

        for(int i = 0; i < n; i++) {

            sum += (long)arr[i] * left[i] * right[i];
            sum %= MOD;
        }

        return (int)sum;
    }
}