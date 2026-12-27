// Last updated: 27/12/2026, 12:47:44
class Solution {
    public String trimTrailingVowels(String s) {
        
        int end= s.length()-1;
        while(end >=0 && isVowel(s.charAt(end)))
            end--;

        return s.substring(0, end+1);
        
    }
    private boolean isVowel(char c){
        return c == 'a' || c == 'e' || c == 'i' 
            || c == 'o' || c == 'u';
    }
}