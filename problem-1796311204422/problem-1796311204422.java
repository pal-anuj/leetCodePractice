// Last updated: 03/12/2026, 20:50:04
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length()!= t.length())
4            return false;
5        HashMap<Character, Integer> map= new HashMap<>();
6        for(int i=0;i<s.length();i++){
7            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
8            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) - 1);
9        }
10
11        for(Map.Entry<Character, Integer> entry : map.entrySet()){
12            if(entry.getValue() != 0)
13                return false; 
14        }
15        return true;
16    }
17}