// Last updated: 27/12/2026, 12:48:28
class Solution {
    public List<List<Integer>> filterOccupiedIntervals(int[][] occupiedIntervals, int freeStart, int freeEnd) {
        int n = occupiedIntervals[0].length;
        Arrays.sort(occupiedIntervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        for (int[] cur : occupiedIntervals) {
            if (merged.isEmpty()) {
                merged.add(new int[] { cur[0], cur[1] });
                continue;
            }

            int[] last = merged.get(merged.size() - 1);

            if (cur[0] <= last[1]+1) {
                last[1] = Math.max(last[1], cur[1]);
            } else {
                merged.add(new int[] { cur[0], cur[1] });
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int[] interval : merged) {
            int start = interval[0];
            int end = interval[1];

            // no overlap    
            if (end < freeStart || start > freeEnd) {
                res.add(Arrays.asList(start, end));
            }
            // Free interval completely covers occupied interval
            else if (start >= freeStart && end <= freeEnd) {
                continue;
            }
            // Free interval is inside occupied interval -> split into two
            else if (start < freeStart && end > freeEnd) {
                res.add(Arrays.asList(start, freeStart - 1));
                res.add(Arrays.asList(freeEnd + 1, end));
            }
            // Overlap on the left
            else if (start >= freeStart) {
                res.add(Arrays.asList(freeEnd + 1, end));
            }
            // Overlap on the right
            else {
                res.add(Arrays.asList(start, freeStart - 1));
            }

        }

        return res;

    }
}