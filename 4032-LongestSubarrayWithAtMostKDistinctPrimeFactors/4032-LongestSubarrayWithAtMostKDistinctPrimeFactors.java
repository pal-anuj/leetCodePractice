// Last updated: 27/12/2026, 12:46:57
class Solution {
    public int longestSubarray(int[] nums, int k) {

        // prime -> how many numbers in current window contain this prime
        Map<Integer, Integer> frequency = new HashMap<>();

        int l = 0;
        int maxLength = 0;
        int distinctPrimes = 0;
        for (int r = 0; r < nums.length; r++) {

            // Get distinct prime factors of nums[right]
            Set<Integer> factors = getPrimeFactors(nums[r]);

            // Add factors of nums[right]
            for (int prime : factors) {

                if (!frequency.containsKey(prime)) {
                    distinctPrimes++;
                    frequency.put(prime, 1);
                } else {
                    frequency.put(prime, frequency.get(prime) + 1);
                }
            }

            // Shrink window if we have more than k distinct primes
            while (distinctPrimes > k) {
                Set<Integer> leftFactors = getPrimeFactors(nums[l]);

                for (int prime : leftFactors) {

                    int count = frequency.get(prime) - 1;

                    if (count == 0) {
                        frequency.remove(prime);
                        distinctPrimes--;
                    } else {
                        frequency.put(prime, count);
                    }
                }

                l++;
            }

            // Current window is valid
            maxLength = Math.max(maxLength, r - l + 1);

        }

        return maxLength;
    }

    private static Set<Integer> getPrimeFactors(int num) {
        Set<Integer> set = new HashSet<>();
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                set.add(i);
                while (num % i == 0) {
                    num /= i;
                }
            }
        }

        if (num > 1) {
            set.add(num);
        }
        return set;
    }
}