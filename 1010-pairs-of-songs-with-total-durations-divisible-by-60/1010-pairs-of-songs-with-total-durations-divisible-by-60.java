class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int i : time) {
            int rem = i % 60;
            int req = (60 - rem) % 60;

            if (map.containsKey(rem)) {
                count += map.get(rem);
            }

            map.put(req, map.getOrDefault(req, 0) + 1);
        }

        return count;
    }
}