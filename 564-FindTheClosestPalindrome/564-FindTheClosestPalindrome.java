// Last updated: 27/12/2026, 12:50:37
class Solution {
    // Any closest palindrome must come from one of these 5 candidates:
    // 1. 10^(len-1) - 1
    // 2. 10^len + 1
    // 3. Palindrome made by mirroring the prefix
    // 4. Palindrome made by mirroring prefix - 1
    // 5. Palindrome made by mirroring prefix + 1
    public String nearestPalindromic(String n) {
        long num = Long.parseLong(n);
        int len = n.length();

        Set<Long> candidates = new HashSet<>();
        candidates.add((long) Math.pow(10, len - 1) - 1);
        candidates.add((long) Math.pow(10, len) + 1);

        int prefixlen = (len + 1) / 2;

        long prefix = Long.parseLong(n.substring(0, prefixlen));
        candidates.add(makePalindrom(prefix, len));
        candidates.add(makePalindrom(prefix - 1, len));
        candidates.add(makePalindrom(prefix + 1, len));

        long res = -1;
        for (long candidate : candidates) {

            if (candidate == num) {
                continue;
            }
            long dif = Math.abs(num - candidate);
            if (res == -1 || dif < Math.abs(num - res) || (dif == Math.abs(num - res) && candidate < res)) {
                res = candidate;
            }
        }
        System.out.println(candidates);
        return String.valueOf(res);

    }

    private long makePalindrom(long prefix, int len) {
        long left= prefix;
        long res = left;
        boolean even = len % 2 == 0;

        if (!even)
            left = left / 10;
        while (left > 0) {
            res = res * 10 + (left % 10);
            left /= 10;
        }
        return res;

        // String left = String.valueOf(prefix);

        // int st = len % 2 == 0 ? left.length() - 1 : left.length() - 2;
        // StringBuilder sb = new StringBuilder(left);

        // for (int i = st; i >= 0; i--) {
        //     sb.append(left.charAt(i));
        // }
        // return Long.parseLong(sb.toString());
    }
}