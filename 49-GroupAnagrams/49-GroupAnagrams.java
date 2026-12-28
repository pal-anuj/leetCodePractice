// Last updated: 28/12/2026, 11:02:32
1class Solution {
2    public List<List<String>> groupAnagrams(String[] strs) {
3        // Map<String, List<String>> map= new HashMap<>();
4        // for(String str : strs){
5        //     char[] chArr= str.toCharArray();
6        //     Arrays.sort(chArr);
7        //     String key= new String(chArr);
8        //     if(map.containsKey(key)){
9        //         List<String> ls= map.get(key);
10        //         ls.add(str);
11        //     }
12        //     else{
13        //         map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
14        //     }
15        // }
16
17        // List<List<String>> res= new ArrayList<>();
18        // for(Map.Entry<String, List<String>> entry : map.entrySet()){
19        //     res.add(entry.getValue());
20        // }
21        // return res;
22
23        // brute force approach
24        int n = strs.length;
25        boolean[] visited = new boolean[n];
26        List<List<String>> result = new ArrayList<>();
27
28        for (int i = 0; i < n; i++) {
29            if (visited[i]) continue;
30
31            List<String> group = new ArrayList<>();
32            group.add(strs[i]);
33            visited[i] = true;
34
35            for (int j = i + 1; j < n; j++) {
36                if (!visited[j] && isAnagram(strs[i], strs[j])) {
37                    group.add(strs[j]);
38                    visited[j] = true;
39                }
40            }
41            result.add(group);
42        }
43        return result;
44    }
45
46    private boolean isAnagram(String s1, String s2) {
47        if (s1.length() != s2.length()) return false;
48
49        int[] count = new int[26];
50        for (int i = 0; i < s1.length(); i++) {
51            count[s1.charAt(i) - 'a']++;
52            count[s2.charAt(i) - 'a']--;
53        }
54
55        for (int c : count) {
56            if (c != 0) return false;
57        }
58        return true;
59    }
60    
61}