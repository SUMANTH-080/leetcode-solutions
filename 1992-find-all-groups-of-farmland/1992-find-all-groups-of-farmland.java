class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        int maxGroups = (m * n + 1) >> 1;
        int[] buf = new int[maxGroups * 4];
        int count = 0;

        for (int r = 0; r < m; r++) {
            int[] row = land[r];
            int[] above = r > 0 ? land[r - 1] : null;

            for (int c = 0; c < n; c++) {
                if (row[c] == 0) continue;
                if (above != null && above[c] == 1) continue;
                if (c > 0 && row[c - 1] == 1) continue;

                // Extend bottom edge downward along column c
                int r2 = r;
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                    r2++;
                }

                // Extend right edge rightward along bottom row r2
                int[] bottomRow = land[r2];
                int c2 = c;
                while (c2 + 1 < n && bottomRow[c2 + 1] == 1) {
                    c2++;
                }

                int base = count << 2;
                buf[base] = r;
                buf[base + 1] = c;
                buf[base + 2] = r2;
                buf[base + 3] = c2;
                count++;

                // Top-left boundary check already skips c + 1 .. c2 on row r;
                // jump straight to c2 to avoid re-reading interior cells of this rectangle
                c = c2;
            }
        }

        int[][] ans = new int[count][4];
        for (int i = 0; i < count; i++) {
            int base = i << 2;
            int[] entry = ans[i];
            entry[0] = buf[base];
            entry[1] = buf[base + 1];
            entry[2] = buf[base + 2];
            entry[3] = buf[base + 3];
        }
        return ans;
    }
}