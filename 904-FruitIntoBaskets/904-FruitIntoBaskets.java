// Last updated: 27/12/2026, 12:49:50
class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxFruits = 0;
        // efficient approach
        HashMap<Integer, Integer> basket = new HashMap<>();
        int left = 0;
        for (int right = 0; right < fruits.length; right++) {
            basket.put(fruits[right], basket.getOrDefault(fruits[right], 0) + 1);

            while (basket.size() > 2) {
                basket.put(fruits[left], basket.get(fruits[left]) - 1);
                if (basket.get(fruits[left]) == 0)
                    basket.remove(fruits[left]);
                left++;
            }
            maxFruits = Math.max(maxFruits, right - left + 1);
        }

        // // brute force time: O(n2)
        // for (int i = 0; i < n; i++) {
        //     Set<Integer> set = new HashSet<>();
        //     int count = 0;
        //     for (int j = i; j < n; j++) {
        //         set.add(fruits[j]);
        //         if (set.size() > 2)
        //             break;
        //         count++;
        //     }
        //     maxFruits = Math.max(maxFruits, count);
        // }

        return maxFruits;
    }
}