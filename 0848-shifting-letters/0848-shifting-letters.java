class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int ascii[] = new int[s.length()];

        // filling this ascii arr
        for(int i = 0; i < s.length(); i++) {
            ascii[i] = s.charAt(i) - 'a';
        }

        int preShifts[] = new int[shifts.length];
        preShifts[shifts.length - 1] = shifts[shifts.length - 1] % 26;
        for(int i = shifts.length - 2; i >= 0; i--) {
            preShifts[i] = (preShifts[i + 1] + shifts[i]) % 26;
        }

        // now we can increment the ascii arr
        for(int i = 0; i < ascii.length; i++) {
            ascii[i] = (ascii[i] + preShifts[i]) % 26;
        }

        StringBuilder sb = new StringBuilder(s.length());
        // now finally incrementing the string
        for(int i = 0; i < s.length(); i++) {
            char c = (char) (ascii[i] + 'a');
            sb.append(c);
        }

        return sb.toString();
    }
}
