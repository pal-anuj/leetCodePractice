// Last updated: 27/12/2026, 12:49:11
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        int maxCandies = 0;
        for (int candy : candies) {
            if (candy > maxCandies) {
                maxCandies = candy;
            }
        }

        List<Boolean> res = new ArrayList<>(n);
        for (int candy : candies) {
            res.add(candy + extraCandies >= maxCandies);
        }

        return res;
    }
}