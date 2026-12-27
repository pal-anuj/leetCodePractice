// Last updated: 27/12/2026, 12:51:22
class Solution {
    public int longestSubstring(String s, int k) {
        if (s.length() < k)
            return 0;

        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] < k) {
                return Math.max(longestSubstring(s.substring(0, i), k),
                        longestSubstring(s.substring(i + 1, s.length()), k));
            }
        }

        return s.length();
        // // Brute force
        // for (int i = 0; i < s.length(); i++) {
        //     int[] freq = new int[26];
        //     for (int j = i; j < s.length(); j++) {
        //         freq[s.charAt(j) - 'a']++;
        //         boolean valid = true;
        //         for (int c : freq) {
        //             if (c > 0 && c < k) {
        //                 valid = false;
        //                 break;
        //             }
        //         }

        //         if (valid) {
        //             maxlen = Math.max(maxlen, j - i + 1);
        //         }
        //     }
        // }
        // return maxlen;
    }
}