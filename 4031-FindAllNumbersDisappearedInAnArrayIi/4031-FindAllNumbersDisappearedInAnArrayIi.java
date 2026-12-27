// Last updated: 27/12/2026, 12:46:52
class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        Set<Integer> set= new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        List<List<Integer>> res= new ArrayList<>();    
        for(int i=lower;i<=upper;i++){
            if(set.contains(i))
                continue;
            else{
                List<Integer> ls= new ArrayList<>();
                ls.add(i);
                while(i <= upper && !set.contains(i)){
                    i++;                        
                }
                ls.add(i-1);
                res.add(ls);
            }
        }
        return res;
    }
}