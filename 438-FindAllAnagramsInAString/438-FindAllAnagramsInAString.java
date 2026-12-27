// Last updated: 27/12/2026, 12:51:08
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] freq = new int[26];
        for (char c : p.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> res = new ArrayList<>();
        int left = 0;
        int right = 0;
        int count = p.length();

        while (right < s.length()) {
            if (freq[s.charAt(right++) - 'a']-- > 0)
                count--;

            if (count == 0)
                res.add(left);

            if (right - left == p.length() && freq[s.charAt(left++) - 'a']++ >= 0)
                count++;
        }

        return res;
    }
}