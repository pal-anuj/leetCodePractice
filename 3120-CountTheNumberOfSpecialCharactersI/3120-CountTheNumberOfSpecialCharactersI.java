// Last updated: 27/12/2026, 12:48:32
class Solution {
    public int numberOfSpecialChars(String word) {
        int[] arr = new int[26];
        int count = 0;
        System.out.println(arr[0]);
        for (char ch = 'a'; ch <= 'z'; ch++) {
            boolean lowerPresent = word.contains(word.valueOf(ch));
            boolean upperPresent = word.contains(word.valueOf(Character.toUpperCase(ch)));

            if (lowerPresent && upperPresent)
                count++;
        }

        return count;
    }
}