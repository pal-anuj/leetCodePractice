// Last updated: 27/12/2026, 12:47:26
class Solution {
    public boolean uniformArray(int[] nums1) {
        int oddCount=0;
        int evenCount=0;
        for(int num : nums1){
            if((num % 2) == 0)
                evenCount++;
            else
                oddCount++;
        }
        return true;
    }
}