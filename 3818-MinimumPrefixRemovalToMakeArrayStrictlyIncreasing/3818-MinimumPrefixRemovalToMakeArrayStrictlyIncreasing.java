// Last updated: 27/12/2026, 12:48:02
class Solution {
    public int minimumPrefixLength(int[] nums) {
   
        int n= nums.length-1;
        for(int i=n-1;i>=0;i--){
             if(nums[i] < nums[i+1])
                continue;
            else
                return i+1;
        }
    
        return 0;
        
    }
}