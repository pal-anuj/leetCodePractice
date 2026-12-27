// Last updated: 27/12/2026, 12:46:54
class Solution {
    public int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {
        for(int i=0;i<n;i++){
            rotateRowByK( n, grid, i, rowShift[i]);
        }

        for(int i=0;i<n;i++){
            rotateColByK( n, grid, i, colShift[i]);
        }

        return grid;
    }

    private void rotateRowByK(int n, int[][] grid, int row, int k){
        k = k % n;
        // Right rotation
        reverseRow(grid, row, 0, k-1);
        reverseRow(grid, row, k, n-1);
        reverseRow(grid, row, 0, n-1);
    }

     private void rotateColByK(int n, int[][] grid, int col, int k){
         k = k % n;
         // Down rotation
        reverseCol(grid, col, 0, k-1);
        reverseCol(grid, col, k, n-1);
         reverseCol(grid, col, 0, n-1);
    }

    private void reverseRow(int[][] grid, int row, int left, int right){
        while(left < right){
            int temp= grid[row][left];
            grid[row][left]= grid[row][right];
            grid[row][right]=temp;
            left++;
            right--;
        }
    }

    private void reverseCol(int[][] grid, int col, int top, int bottom){
        while(top < bottom){
            int temp= grid[top][col];
            grid[top][col]= grid[bottom][col];
            grid[bottom][col]=temp;
            top++;
            bottom--;
        }
    }
}