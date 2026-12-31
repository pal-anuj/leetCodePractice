// Last updated: 31/12/2026, 11:08:30
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int k = 0;
4        for (int i = 1; i < nums.length; i++) {
5            if (nums[i] != nums[k]) {
6                System.out.println(nums[i]);
7                k++;
8                int temp = nums[k];
9                nums[k] = nums[i];
10                nums[i] = temp;
11            }
12        }
13        return k+1;
14    }
15}