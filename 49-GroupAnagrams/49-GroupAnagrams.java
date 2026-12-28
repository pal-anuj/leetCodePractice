// Last updated: 28/12/2026, 11:03:57
1class Solution {
2    public List<List<String>> groupAnagrams(String[] strs) {
3        Map<String, List<String>> map= new HashMap<>();
4        for(String str : strs){
5            char[] chArr= str.toCharArray();
6            Arrays.sort(chArr);
7            String key= new String(chArr);
8            if(map.containsKey(key)){
9                List<String> ls= map.get(key);
10                ls.add(str);
11            }
12            else{
13                map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
14            }
15        }
16
17        List<List<String>> res= new ArrayList<>();
18        for(Map.Entry<String, List<String>> entry : map.entrySet()){
19            res.add(entry.getValue());
20        }
21
22    //     // brute force approach
23    //     int n = strs.length;
24    //     boolean[] visited = new boolean[n];
25    //     List<List<String>> res = new ArrayList<>();
26
27    //     for (int i = 0; i < n; i++) {
28    //         if (visited[i]) continue;
29
30    //         List<String> group = new ArrayList<>();
31    //         group.add(strs[i]);
32    //         visited[i] = true;
33
34    //         for (int j = i + 1; j < n; j++) {
35    //             if (!visited[j] && isAnagram(strs[i], strs[j])) {
36    //                 group.add(strs[j]);
37    //                 visited[j] = true;
38    //             }
39    //         }
40    //         res.add(group);
41    //     }
42
43        return res;
44    }
45
46    // private boolean isAnagram(String s1, String s2) {
47    //     if (s1.length() != s2.length()) return false;
48
49    //     int[] count = new int[26];
50    //     for (int i = 0; i < s1.length(); i++) {
51    //         count[s1.charAt(i) - 'a']++;
52    //         count[s2.charAt(i) - 'a']--;
53    //     }
54
55    //     for (int c : count) {
56    //         if (c != 0) return false;
57    //     }
58    //     return true;
59    // }
60    
61}