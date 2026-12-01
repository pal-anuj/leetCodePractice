// Last updated: 02/12/2026, 00:01:44
1class Solution {
2    public boolean isPalindrome(String s) {
3        String str = s.toLowerCase();
4        str = str.replaceAll("[^A-Za-z0-9]", "");
5        
6        int l = 0;
7        int r = str.length() - 1;
8        while (l <= r) {
9            if (str.charAt(l++) != str.charAt(r--)) {
10                return false;
11            }
12        }
13        return true;
14    }
15}