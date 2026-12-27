// Last updated: 27/12/2026, 12:49:47
class Solution {
    public int minAddToMakeValid(String s) {
        int counterOpen =0; int counterClose=0;
        for(int i =0;i<s.length();i++){
            if(s.charAt(i)=='(')
                counterOpen++;
            else if(counterOpen>0)
                counterOpen--;
            else
                counterClose++;
        }
        return counterOpen+counterClose;
    }
}