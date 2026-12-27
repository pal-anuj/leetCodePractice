// Last updated: 27/12/2026, 12:49:57
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int count = 0;
        int l = 0;
        int r = people.length - 1;
        while (l <= r) {
            if (people[r] + people[l] <= limit) {
                l++;
            }
            r--;
            count++;
        }
        return count;
    }
}