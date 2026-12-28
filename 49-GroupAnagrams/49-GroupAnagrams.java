// Last updated: 28/12/2026, 11:04:23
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
21        return res;
22    }    
23
24    //     // brute force approach
25    //     int n = strs.length;
26    //     boolean[] visited = new boolean[n];
27    //     List<List<String>> res = new ArrayList<>();
28
29    //     for (int i = 0; i < n; i++) {
30    //         if (visited[i]) continue;
31
32    //         List<String> group = new ArrayList<>();
33    //         group.add(strs[i]);
34    //         visited[i] = true;
35
36    //         for (int j = i + 1; j < n; j++) {
37    //             if (!visited[j] && isAnagram(strs[i], strs[j])) {
38    //                 group.add(strs[j]);
39    //                 visited[j] = true;
40    //             }
41    //         }
42    //         res.add(group);
43    //     }
44
45    //     return res;
46    // }
47
48    // private boolean isAnagram(String s1, String s2) {
49    //     if (s1.length() != s2.length()) return false;
50
51    //     int[] count = new int[26];
52    //     for (int i = 0; i < s1.length(); i++) {
53    //         count[s1.charAt(i) - 'a']++;
54    //         count[s2.charAt(i) - 'a']--;
55    //     }
56
57    //     for (int c : count) {
58    //         if (c != 0) return false;
59    //     }
60    //     return true;
61    // }
62    
63}