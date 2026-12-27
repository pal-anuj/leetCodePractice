// Last updated: 27/12/2026, 12:51:13
class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int r = 0;
        int maxlen = 0;
        int maxf = 0;

        int[] freq = new int[26];
        while (r < s.length()) {
            char ch = s.charAt(r);
            freq[ch - 'A']++;
            maxf = Math.max(maxf, freq[ch - 'A']);

            if ((r - l + 1) - maxf > k) {
                freq[s.charAt(l) - 'A']--;
                maxf = 0;
                // for (int i = 0; i < 26; i++) {
                    // maxf = Math.max(maxf, freq[i]);
                // }
                l++;
            }

            if ((r - l + 1) - maxf <= k)
                maxlen = Math.max(maxlen, r - l + 1);

            r++;
        }
        return maxlen;

        // // Brute force approach
        // for (int i = 0; i < n; i++) {
        //     int[] freq = new int[26];
        //     int maxfreq= 0;
        //     for (int j = i; j < n; j++) {

        //         char ch = s.charAt(j);
        //         freq[ch - 'A']++;

        //         maxfreq = Math.max(maxfreq, freq[ch-'A']);

        //         int len = j - i + 1;
        //         if (len - maxfreq <= k) {
        //             res = Math.max(res, len);
        //         }
        //     }
        // }
        // return res;
    }
}