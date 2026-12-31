// Last updated: 31/12/2026, 09:52:05
1class Solution {
2
3    // [-4,-1,-1,0,1,2]
4    public List<List<Integer>> threeSum(int[] nums) {
5        int n = nums.length;
6        Arrays.sort(nums);
7        List<List<Integer>> res = new ArrayList<>();
8        Set<List<Integer>> set = new HashSet<>();
9        for (int i = 0; i < n; i++) {
10            int l = i + 1;
11            int r = n - 1;
12
13            while (l < r) {
14                int sum = nums[i] + nums[l] + nums[r];
15                if (sum > 0){
16                    r--;
17                }
18                else if (sum < 0){
19                    l++;
20                }
21                else {
22                    List<Integer> ls = Arrays.asList(nums[i], nums[l], nums[r]);
23                    if (!set.contains(ls)) {
24                        res.add(ls);
25                        set.add(ls);
26                    }
27                    l++;
28                }
29            }
30        }
31        return res;
32    }
33}