// Last updated: 27/12/2026, 12:46:59
class Solution {
    public long maxSum(int[] nums, int k, int mul) {
        int n = nums.length;
        Arrays.sort(nums);

        long res = 0;
        int use = Math.min(k, Math.max(0, mul - 1));

        int idx = nums.length - 1;

        // Use beneficial multipliers (>1)
        for (int i = 0; i < use; i++) {
            res += 1L * nums[idx--] * (mul--);
        }

        // Remaining selected elements are simply added
        while (k > use) {
            res += nums[idx--];
            k--;
        }

        return res;
    }
}