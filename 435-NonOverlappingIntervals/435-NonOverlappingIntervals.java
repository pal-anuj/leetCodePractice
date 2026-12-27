// Last updated: 27/12/2026, 12:51:11
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        if (n <= 1)
            return 0;
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int count = 1;
        int lastEnd = intervals[0][1];
        System.out.println("lastEnd1= "+ lastEnd);
        for (int i = 1; i < n; i++) {
            if (intervals[i][0] >= lastEnd) {
                count++;
                lastEnd = intervals[i][1];
                System.out.println("lastEnd= "+ lastEnd);
            }
        }
        
        // [[1,2],[2,3],[3,4],[1,3]]
        // sorting -> [[1,2],[1,3],[2,3],[3,4]]
        // Sort by End -> [[3,4],[2,3],[1,3],[1,2]]

        return n - count;
    }
}