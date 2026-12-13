class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        int i = 0, j = 1;
        while(i < s.length()) {
            
            char ch = s.charAt(i);
            if(j > s.length() - 1 && i < s.length()) {
                sb.append(ch);
                break;
            }
            sb.append(ch);
            int num = s.charAt(j) - '0'; // "2" - "0" --> 2

            ch += num;
            sb.append(ch);
            i+=2;
            j+=2;
        }

        return sb.toString();
    }
}