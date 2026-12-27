// Last updated: 27/12/2026, 13:02:01
1class Solution {
2    public int[] intersect(int[] nums1, int[] nums2) {
3        if (nums1.length > nums2.length)
4            return intersect(nums2, nums1);
5
6        Map<Integer, Integer> map1 = new HashMap<>();
7        for (int num : nums1) {
8            map1.put(num, map1.getOrDefault(num, 0) + 1);
9        }
10
11        List<Integer> ls = new ArrayList<>();
12        for (int num : nums2) {
13            int count = map1.getOrDefault(num, 0);
14            if (count > 0) {
15                ls.add(num);
16                map1.put(num, count - 1);
17            }
18        }
19
20        return ls.stream()
21                .mapToInt(Integer::intValue)
22                .toArray();
23    }
24}