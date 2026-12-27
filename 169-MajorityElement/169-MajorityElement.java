// Last updated: 27/12/2026, 12:17:40
1class Solution {
2    public int majorityElement(int[] nums) {
3        Map<Integer, Integer> freq = new HashMap<>();
4        int n = nums.length;
5
6        for (int i = 0; i < nums.length; i++) {
7            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
8        }
9
10        for(Map.Entry<Integer,Integer> entry : freq.entrySet()){
11            if(entry.getValue() > n/2){
12                return entry.getKey();
13            }
14        }
15        return -1;
16    }
17}