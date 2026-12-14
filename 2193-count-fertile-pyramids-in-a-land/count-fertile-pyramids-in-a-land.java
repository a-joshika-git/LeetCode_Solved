class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Pyramids with apex at the top (expanding downward)
        int[][] down = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == m - 1) {
                        down[r][c] = 1;
                    } else {
                        int left = (c > 0) ? down[r + 1][c - 1] : 0;
                        int mid = down[r + 1][c];
                        int right = (c + 1 < n) ? down[r + 1][c + 1] : 0;
                        down[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    }
                    if (down[r][c] > 1) {
                        total += down[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids with apex at the bottom (expanding upward)
        int[][] up = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == 0) {
                        up[r][c] = 1;
                    } else {
                        int left = (c > 0) ? up[r - 1][c - 1] : 0;
                        int mid = up[r - 1][c];
                        int right = (c + 1 < n) ? up[r - 1][c + 1] : 0;
                        up[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    }
                    if (up[r][c] > 1) {
                        total += up[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}