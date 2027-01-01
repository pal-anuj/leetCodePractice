// Last updated: 01/01/2027, 20:18:15
1class Solution {
2    public int maxProfit(int[] prices) {
3        int maxP = 0;
4        int minP = prices[0];
5        for (int i = 1; i < prices.length; i++) {
6            if (prices[i] > minP) {
7                maxP = Math.max(maxP, prices[i] - minP);
8            } else {
9                if (prices[i] < minP) {
10                    minP = prices[i];
11                }
12            }
13        }
14        return maxP;
15    }
16}