// Last updated: 27/12/2026, 12:48:39
class Solution {
    HashMap<Integer, Integer> freq = new HashMap<>();

    public int beautifulSubsets(int[] nums, int k) {
        return beautifulSubsets(nums, k, 0) - 1;
    }

    private int beautifulSubsets(int[] nums, int k, int idx) {

        // Reached the end
        // One valid subset has been formed
        if (idx == nums.length)
            return 1;

        // not take current element
        int count = beautifulSubsets(nums, k, idx + 1);

        // 2. Take current element if it doesn't conflict
        int num = nums[idx];

        if (!freq.containsKey(num - k) && !freq.containsKey(num + k)) {

            // Take
            freq.put(num, freq.getOrDefault(num, 0) + 1);

            count += beautifulSubsets(nums, k, idx + 1);

            // backtrack
            freq.put(num, freq.getOrDefault(num, 0) - 1);
            if (freq.get(num) == 0)
                freq.remove(num);

        }

        return count;
    }
}