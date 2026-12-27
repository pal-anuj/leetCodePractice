// Last updated: 27/12/2026, 12:47:14
class Solution {
    public int firstMatchingIndex(String s) {
        int l=0;
        int h=s.length()-1;
        while(l<=h){
            if(s.charAt(l) == s.charAt(h))
                return l;
            l++; h--;
        }
        return -1;
    }
}