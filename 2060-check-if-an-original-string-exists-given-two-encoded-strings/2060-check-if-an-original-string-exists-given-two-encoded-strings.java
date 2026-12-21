class Solution {
    private static final int OFFSET = 1000;
    private static final int DIFF_RANGE = 2001;

    private char[] a;
    private char[] b;
    private int n;
    private int m;
    // visited[state] == 0: unvisited, 1: failed (dead end)
    private byte[] dead;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        n = a.length;
        m = b.length;

        // State space: (i in [0..n]) x (j in [0..m]) x (diff + OFFSET in [0..2000])
        int totalStates = (n + 1) * (m + 1) * DIFF_RANGE;
        dead = new byte[totalStates];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        int idx = ((i * (m + 1) + j) * DIFF_RANGE) + (diff + OFFSET);
        if (dead[idx] == 1) {
            return false;
        }

        // 1. If s1 has a digit run at i, expand all 1-, 2-, and 3-digit numbers
        if (i < n && a[i] >= '1' && a[i] <= '9') {
            int val = 0;
            for (int p = i; p < n && p < i + 3 && a[p] >= '0' && a[p] <= '9'; p++) {
                val = val * 10 + (a[p] - '0');
                if (dfs(p + 1, j, diff - val)) {
                    return true;
                }
            }
            dead[idx] = 1;
            return false;
        }

        // 2. If s2 has a digit run at j, expand all 1-, 2-, and 3-digit numbers
        if (j < m && b[j] >= '1' && b[j] <= '9') {
            int val = 0;
            for (int p = j; p < m && p < j + 3 && b[p] >= '0' && b[p] <= '9'; p++) {
                val = val * 10 + (b[p] - '0');
                if (dfs(i, p + 1, diff + val)) {
                    return true;
                }
            }
            dead[idx] = 1;
            return false;
        }

        // 3. Both pointers are on letters (or one is at end): consume pending wildcard debt
        if (diff > 0) {
            // s2 still has `diff` unmatched wildcard chars to absorb against s1
            if (i < n && dfs(i + 1, j, diff - 1)) {
                return true;
            }
        } else if (diff < 0) {
            // s1 still has `-diff` unmatched wildcard chars to absorb against s2
            if (j < m && dfs(i, j + 1, diff + 1)) {
                return true;
            }
        } else {
            // diff == 0: both must have a matching literal character
            if (i < n && j < m && a[i] == b[j] && dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        dead[idx] = 1;
        return false;
    }
}