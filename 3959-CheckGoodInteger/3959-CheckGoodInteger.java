// Last updated: 27/12/2026, 12:47:09
class Solution {
    public boolean checkGoodInteger(int n) {
        int m = n;
        int squareSum = 0;
        int digitSum = 0;
        do {
            int num = n % 10;
            n = n / 10;
            digitSum += num;
            num *= num;
            squareSum += num;
        }while (n > 0);

            System.out.println("squareSum=" + squareSum);
            System.out.println("digitSum=" + digitSum);

        return (squareSum - digitSum) >= 50;
    }
}