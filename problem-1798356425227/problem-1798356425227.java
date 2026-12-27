// Last updated: 27/12/2026, 12:57:05
1class Solution {
2    public int[] intersect(int[] nums1, int[] nums2) {
3        List<Integer> ls= new ArrayList<>();
4        Map<Integer,Integer> map1= new HashMap<>();
5        for(int num : nums1){
6            map1.put(num, map1.getOrDefault(num, 0)+1);
7        }
8
9        for(int num : nums2){
10            if(map1.containsKey(num)){
11                ls.add(num);
12                map1.computeIfPresent(num, (k, v) -> v - 1);
13                if(map1.get(num)<=0){
14                    map1.remove(num);
15                }
16            }
17        }
18
19        return ls.stream()
20                .mapToInt(Integer::intValue)
21                .toArray();
22    }
23}