// Last updated: 27/12/2026, 12:49:39
class Solution {
    public int longestOnes(int[] nums, int k) {
        int maxCount = 0;
        int l = 0;
        int zeros = 0;
        for (int r = 0; r < nums.length; r++) {
            if (nums[r] == 0) {
                zeros++;
            }

            while (zeros > k) {
                if (nums[l] == 0) {
                    zeros--;
                }
                l++;
            }

            maxCount = Math.max(maxCount, r - l + 1);
        }
        return maxCount;
    }
}