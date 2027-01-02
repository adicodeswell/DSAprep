class Solution {
    public int secondHighest(String s) {
        int high = -1;
        int secondHigh = -1;

        for(char c: s.toCharArray()) {
            if(Character.isDigit(c)) {
                int x = c - '0';

                if (x > high) {

                    secondHigh = high;
                    high = x;
                }
                
                if(x < high && x > secondHigh) {
                    secondHigh = x;
                }
            }
        }

        return secondHigh;
    }
}