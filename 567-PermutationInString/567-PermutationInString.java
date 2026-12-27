// Last updated: 27/12/2026, 12:50:36
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int windSize = s1.length();

        int[] freq = new int[26];
        for(int i = 0; i < windSize; i++) {
            freq[s1.charAt(i) - 'a']++;
        }
        
        for(int i = 0; i < s2.length(); i++) {
            int[] windFreq = new int[26];
            int windIdx = 0;
            int idx = i;

            while (windIdx < windSize && idx < s2.length()) {
                windFreq[s2.charAt(idx) - 'a']++;
                windIdx++;
                idx++;
            }

            if (isfreqSame(freq, windFreq))
                return true;

        }
        return false;
    }

    public boolean isfreqSame(int[] arr1, int[] arr2) {
        for (int i = 0; i < 26; i++) {
            if (arr1[i] != arr2[i])
                return false;
        }
        return true;
    }
}