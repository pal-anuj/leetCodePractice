// Last updated: 27/12/2026, 12:51:00
class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int n = nums1.length;
        int tuples = 0;
        Map<Integer, Integer> map = new HashMap<>(); // sum -> frequency
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int sum = nums1[i] + nums2[j];
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int target = 0 - (nums3[i] + nums4[j]);
                if (map.containsKey(target)) {
                    tuples += map.get(target);
                }
            }
        }

        // // Brute force Approach Time: O(n4)
        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < n; j++) {
        //         for (int k = 0; k < n; k++) {
        //             for (int l = 0; l < n; l++) {
        //                 if (nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0)
        //                     tuples++;
        //             }
        //         }
        //     }
        // }

        return tuples;
    }
}