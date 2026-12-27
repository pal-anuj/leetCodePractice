// Last updated: 27/12/2026, 12:47:11
class Solution {
    public int sumOfGoodIntegers(int n, int k) {
        int sum = 0;
        for (int i = 1; i <= 200; i++) {
            int dif = Math.abs(n - i);

            System.out.println( n & i);
            if (dif <= k  && (n & i) == 0){
                System.out.println("i="+i+" , dif= "+dif);
                sum += i;
            }
        }
        return sum;
    }
}