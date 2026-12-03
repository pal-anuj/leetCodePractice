// Last updated: 03/12/2026, 20:43:17
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        Set<Integer> set= new HashSet<>();
4        for(int num : nums){
5            if(set.contains(num))
6                return true;
7            set.add(num);    
8        }
9        return false;
10    }
11}