// Last updated: 27/12/2026, 12:51:37
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Boolean> map = new HashMap<>();
        for (int num : nums1)
            map.put(num, false);

        int j = 0;
        for (int num : nums2) {
            if (map.containsKey(num) && map.get(num) == false) {
                res.add(num);
                map.put(num, true);
            }
        }
        return res.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}