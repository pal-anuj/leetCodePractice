// Last updated: 27/12/2026, 12:46:56
class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder sb= new StringBuilder();
        
        // Convert every character to 8-bit binary
        for (char c : s.toCharArray()) {
            String binary = String.format(
                "%8s",
                Integer.toBinaryString(c)
            ).replace(' ', '0');

            sb.append(binary);
        }

        int l=0;
        int r=sb.length()-1;
        while(l<=r){
            if(sb.charAt(l) != sb.charAt(r))
                return false;

            l++;
            r--;
        }
        return true;
    }
}