// Last updated: 27/12/2026, 12:49:16
class Solution {
    public String freqAlphabets(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if(i+2 < s.length() && s.charAt(i+2) == '#'){
                int num= (s.charAt(i) - '0') * 10 + (s.charAt(i+1) - '0');
                char c= (char)('a' + num - 1);
                sb.append(c);
                i+=2;
            }
            else{
                int num= s.charAt(i)-'0';
                char c= (char) ('a' + num -1);
                sb.append(c);
            }
            
        }
        return sb.toString();
    }
}