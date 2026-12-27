// Last updated: 27/12/2026, 12:26:16
1class Solution {
2    public int majorityElement(int[] nums) {
3        // becuase of this line You may assume that the 
4        // majority element always exists in the array.
5        // we can write this simple logic
6        int candidate=0;
7        int votes=0;
8        for(int num : nums){
9            if(votes==0) candidate = num;
10            votes += candidate==num ? 1 : -1;
11        }
12        return candidate;
13
14
15        // // naive approach
16        // int n = nums.length;
17        // Map<Integer, Integer> freq = new HashMap<>();
18        // for (int i = 0; i < nums.length; i++) {
19        //     freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
20        // }
21
22        // for(Map.Entry<Integer,Integer> entry : freq.entrySet()){
23        //     if(entry.getValue() > n/2){
24        //         return entry.getKey();
25        //     }
26        // }
27        // return -1;
28    }
29}