// Last updated: 27/12/2026, 12:50:27
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    int area = dfs(grid, i, j);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }

    // private int bfs(int[][] grid, int r, int c) {
    //     //BFS approach
    //     Queue<int[]> q = new LinkedList<>();
    //     int[][] dir = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    //     // Mark visited when adding to queue
    //     q.add(new int[] { r, c });
    //     grid[r][c] = 0;

    //     int cellCount = 0;
    //     while (!q.isEmpty()) {
    //         int[] cur = q.poll();
    //         int row = cur[0];
    //         int col = cur[1];
    //         cellCount++;

    //         for (int[] d : dir) {
    //             int nr = row + d[0];
    //             int nc = col + d[1];

    //             // Boundary + water check
    //             if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && grid[nr][nc] == 1) {
    //                 q.offer(new int[] { nr, nc });
    //                 // Mark visited immediately
    //                 grid[nr][nc] = 0;
    //             }
    //         }

    //     }
    //     return cellCount;
    // }

    private int dfs(int[][] grid, int r, int c) {
        // DFS approach

        // Boundary + water check
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length ||
                grid[r][c] == 0) {
            return 0;
        }

        grid[r][c] = 0;
        int area = 1;
        area += dfs(grid, r + 1, c);
        area += dfs(grid, r - 1, c);
        area += dfs(grid, r, c + 1);
        area += dfs(grid, r, c - 1);

        return area;
    }
}