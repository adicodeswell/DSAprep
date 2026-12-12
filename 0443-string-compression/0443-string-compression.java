class Solution {
    public int compress(char[] chars) {
        int j = 1; // for modifying
        int count = 1;

        for(int i = 1; i < chars.length; i++) {

            while(i < chars.length && chars[i] == chars[i-1]) {
                count++;
                i++;
            }

            // now I can modify so....
            if(count > 1) {
                String str = String.valueOf(count);
                int k = 0;

                while(k < str.length()) {
                    chars[j] = str.charAt(k);
                    j++;
                    k++;
                }

                count = 1;
            }

            if(i < chars.length) {
                chars[j] = chars[i];
                j++;
            }
        }

        return j;
    }
}