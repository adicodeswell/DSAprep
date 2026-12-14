class Solution {
    public int countOfSubstrings(String word, int k) {
        int count = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        int ans = 0;
        int extra = 0;

        int i = 0, j = 0;

        while(j < word.length()) {
            char ch = word.charAt(j);

            if(isVowel(ch)) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            } else {
                count++;
            }

            // Shrink the window if consonants exceed k
            while(count > k) {
                char left = word.charAt(i);

                if(isVowel(left)) {
                    map.put(left, map.get(left) - 1);

                    if(map.get(left) == 0) {
                        map.remove(left);
                    }
                } else {
                    count--;
                }

                i++;
                extra = 0;
            }

            if(map.size() == 5 && count == k) {

                // Remove duplicate vowels from the beginning
                while(map.getOrDefault(word.charAt(i), 0) > 1) {
                    char left = word.charAt(i);
                    map.put(left, map.get(left) - 1);

                    i++;
                    extra++;
                }

                ans += 1 + extra;
            }

            j++;
        }

        return ans;
    }

    private boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i'
            || ch == 'o' || ch == 'u';
    }
}