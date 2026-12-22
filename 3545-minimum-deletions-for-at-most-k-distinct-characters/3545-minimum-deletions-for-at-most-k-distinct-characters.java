class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(char n: s.toCharArray()) {
            map.put(n, map.getOrDefault(n,0)+1);
        }

        Integer val[] = map.values().toArray(new Integer[0]); // had to search this conversion
        int last = val.length;
        Arrays.sort(val, (a,b) -> Integer.compare(b,a));

        int ans = 0;
        while(last > k) {
            ans+=val[last-1];
            last--;
        }

        return ans;
    }
}