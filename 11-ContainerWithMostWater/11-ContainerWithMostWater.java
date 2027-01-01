// Last updated: 01/01/2027, 19:58:48
1class Solution {
2    public int maxArea(int[] height) {
3        int n = height.length - 1;
4        int res = 0;
5        int l = 0;
6        int r = n;
7
8        while (l < r) {
9            int min = Math.min(height[l], height[r]);
10            int dis = r - l;
11            int maxWater = min * dis;
12            res = Math.max(res, maxWater);
13            if (height[l] < height[r]) {
14                l++;
15            } else {
16                r--;
17            }
18        }
19        return res;
20    }
21}