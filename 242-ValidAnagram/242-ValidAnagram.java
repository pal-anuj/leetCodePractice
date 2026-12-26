// Last updated: 26/12/2026, 20:31:59
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!= t.length())
4            return false;
5        HashMap<Character, Integer> freq= new HashMap<>();
6
7        for(int i=0;i<s.length();i++){
8            freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i), 0)+1);
9            freq.put(t.charAt(i), freq.getOrDefault(t.charAt(i), 0)-1);
10        }
11
12        for(Map.Entry<Character,Integer> mapEntry : freq.entrySet()){
13            if(mapEntry.getValue()!=0)
14                return false;
15        }
16
17        return true;
18    }
19}