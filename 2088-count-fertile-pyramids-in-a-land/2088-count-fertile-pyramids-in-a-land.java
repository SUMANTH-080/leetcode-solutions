class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) return 0;

        int[] prev = new int[n];
        int[] curr = new int[n];
        int total = 0;

        // 1. Normal pyramids (apex at (r, c) expanding downward into r + 1)
        for (int r = m - 1; r >= 0; r--) {
            int[] row = grid[r];
            for (int c = 0; c < n; c++) {
                if (row[c] == 0) {
                    curr[c] = 0;
                } else if (r == m - 1 || c == 0 || c == n - 1) {
                    curr[c] = 1;
                } else {
                    int minChild = prev[c - 1];
                    if (prev[c] < minChild) minChild = prev[c];
                    if (prev[c + 1] < minChild) minChild = prev[c + 1];
                    int h = 1 + minChild;
                    curr[c] = h;
                    total += h - 1;
                }
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }

        java.util.Arrays.fill(prev, 0);
        java.util.Arrays.fill(curr, 0);

        // 2. Inverse pyramids (apex at (r, c) expanding upward into r - 1)
        for (int r = 0; r < m; r++) {
            int[] row = grid[r];
            for (int c = 0; c < n; c++) {
                if (row[c] == 0) {
                    curr[c] = 0;
                } else if (r == 0 || c == 0 || c == n - 1) {
                    curr[c] = 1;
                } else {
                    int minParent = prev[c - 1];
                    if (prev[c] < minParent) minParent = prev[c];
                    if (prev[c + 1] < minParent) minParent = prev[c + 1];
                    int h = 1 + minParent;
                    curr[c] = h;
                    total += h - 1;
                }
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }

        return total;
    }
}