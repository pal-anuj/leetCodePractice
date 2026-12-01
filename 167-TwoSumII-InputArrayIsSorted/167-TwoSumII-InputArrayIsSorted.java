// Last updated: 02/12/2026, 00:22:54
1class Solution {
2    public int[] twoSum(int[] numbers, int target) {
3        // int n = numbers.length;
4        // for (int i = 0; i < n; i++) {
5        //     for (int j = i + 1; j < n; j++) {
6        //         if (numbers[i] + numbers[j] == target) {
7        //             return new int[] { i+1, j+1 };
8        //         }
9        //     }
10        // }
11
12        int l = 0;
13        int h = numbers.length - 1;
14
15        while (l < h) {
16            int sum = numbers[l] + numbers[h];
17            if (sum > target) {
18                h--;
19            } else if (sum < target) {
20                l++;
21            } else {
22                return new int[] { l + 1, h + 1 };
23            }
24        }
25        return new int[2];
26    }
27}