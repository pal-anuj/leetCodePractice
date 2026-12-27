// Last updated: 27/12/2026, 12:41:24
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n = nums.length;
4        int expectedSum = (n * (n + 1)) / 2; // Sum of n natural numbers
5        int curSum = 0;
6        for (int num : nums) {
7            curSum += num;
8        }
9        return expectedSum == curSum ? 0 : expectedSum - curSum;
10
11        // // brute force        
12        // for(int i=0;i<n;i++){
13        //     boolean numFound=false;
14        //     for(int j=0;j<n;j++){
15        //         if(i==nums[j]){
16        //             numFound=true;
17        //             break;
18        //         }
19        //     }
20        //     if(!numFound)
21        //         return i;
22        // }
23        // return n;
24    }
25}