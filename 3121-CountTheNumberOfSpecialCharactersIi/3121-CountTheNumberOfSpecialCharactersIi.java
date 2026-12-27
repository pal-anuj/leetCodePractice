// Last updated: 27/12/2026, 12:48:35
class Solution {
    public int numberOfSpecialChars(String word) {
        int n = word.length();
        int count = 0;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            boolean ignoreChar = false;
            // efficient approach
            int lastLower = word.lastIndexOf(ch);
            int firstUpper = word.indexOf(Character.toUpperCase(ch));

            if (lastLower != -1 && firstUpper != -1 && lastLower < firstUpper)
                count++;

            // brute force O(26 * n)
            // for (int j = n - 1; j >= 0; j--) {
            //     if (ch == word.charAt(j))
            //         break;
            //     if (Character.toUpperCase(ch) == word.charAt(j)) {
            //         j = j - 1;
            //         boolean validLower = false;
            //         while (j >= 0) {
            //             if (validLower && Character.toUpperCase(ch) == word.charAt(j)) {
            //                 ignoreChar = true;
            //                 validLower = false;
            //                 System.out.println("Anuj=> " + j);
            //                 break;
            //             }

            //             if (word.charAt(j) == ch) {
            //                 // System.out.println(j);
            //                 validLower = true;
            //             }
            //             j--;
            //         }
            //         if (validLower) {
            //             System.out.println(ch + ", j=>" + j);
            //             count++;
            //             break;
            //         }

            //         if (ignoreChar)
            //             break;
            //     }
            // }
        }
        return count;
    }
}