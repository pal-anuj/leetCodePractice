// Last updated: 27/12/2026, 12:51:26
class Solution {
    public int firstUniqChar(String s) {
        int n = s.length();

        // optimized Approach
        // Frequency array for 26 lowercase letters
        int[] charfreq = new int[26];

        // Count frequency of each character 
        for (int i = 0; i < n; i++) {
            char currentChar = s.charAt(i);
            charfreq[currentChar - 'a']++;
        }

        // Find first character with frequency 1
        for (int i = 0; i < n; i++) {
            char currentChar = s.charAt(i);
            if (charfreq[currentChar - 'a'] == 1)
                return i;
        }
        return -1;

        /*
        // Efficient Approach
        Map<Character, Integer> map = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        
        for (int i = 0; i < n; i++) {
            if (map.get(s.charAt(i)) == 1)
                return i;
        }
        return -1;
        */

        /* // Brute force approach
        for (int i = 0; i < n; i++) {
            boolean repeated = false;
            for (int j = 0; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && i != j) {
                    repeated = true;
                    break;
                }
            }
            if (repeated == false)
                return i;
        }
        return -1;
        */

    }
}