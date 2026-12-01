// Last updated: 01/12/2026, 18:59:57
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int nextNonZero = 0;
4        for (int i = 0; i < nums.length; i++) {
5            if (nums[i] != 0) {
6                int temp = nums[nextNonZero];
7                nums[nextNonZero] = nums[i];
8                nums[i] = temp;
9                nextNonZero++;
10            }
11        }
12    }
13}