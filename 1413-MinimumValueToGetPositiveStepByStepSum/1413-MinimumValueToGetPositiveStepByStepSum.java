// Last updated: 27/12/2026, 12:49:13
class Solution {
    public int minStartValue(int[] nums) {
        int sum = 0;
        int minSum = 0;
        for (int num : nums) {
            sum += num;
            minSum = Math.min(minSum, sum);
        }
        // System.out.println(minSum);
        return 1 - minSum;
    }
}