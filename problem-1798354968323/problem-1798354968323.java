// Last updated: 27/12/2026, 12:32:48
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n= nums.length;
4        for(int i=0;i<n;i++){
5            boolean numFound=false;
6            for(int j=0;j<n;j++){
7                if(i==nums[j]){
8                    numFound=true;
9                    break;
10                }
11            }
12            if(!numFound)
13                return i;
14        }
15        return n;
16    }
17}