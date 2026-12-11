class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;
        if (n <= 1) return true;

        // 1. Backward greedy pass: suff[i] = largest start index in t for s[i..n-1], or -1
        int[] suff = new int[n + 1];
        suff[n] = m;
        int j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            char target = s.charAt(i);
            while (j >= 0 && t.charAt(j) != target) {
                j--;
            }
            if (j < 0) {
                while (i >= 0) {
                    suff[i--] = -1;
                }
                break;
            }
            suff[i] = j--;
        }

        // 0 replacements needed if the entire string already matches
        if (suff[0] >= 0) return true;

        // 2. Forward greedy pass: p tracks the earliest end index in t for s[0..k-1]
        int p = -1;
        for (int k = 0; k < n; k++) {
            // Match replaced s[k] at t[p + 1], leaving t[p + 2 .. m - 1] for s[k + 1 .. n - 1]
            if (p + 2 <= suff[k + 1]) {
                return true;
            }

            char target = s.charAt(k);
            p++;
            while (p < m && t.charAt(p) != target) {
                p++;
            }
            if (p >= m) break;
        }

        return false;
    }
}