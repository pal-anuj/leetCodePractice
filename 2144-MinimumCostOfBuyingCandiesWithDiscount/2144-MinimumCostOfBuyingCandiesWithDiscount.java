// Last updated: 27/12/2026, 12:48:48
class Solution {
    public int minimumCost(int[] cost) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int candy : cost) {
            pq.add(candy);
        }

        int totalCost = 0;
        int count = 0;
        while (!pq.isEmpty()) {
            if (count == 2) {
                pq.poll();
                count = 0;
                continue;
            }
            totalCost += pq.poll();
            count++;
        }
        return totalCost;
    }
}