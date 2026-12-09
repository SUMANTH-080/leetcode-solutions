class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        // 1. Pack allowed replacements for each character into a 62-bit mask
        long[] allow = new long[128];
        for (int c = '0'; c <= '9'; c++) allow[c] = 1L << (c - '0');
        for (int c = 'A'; c <= 'Z'; c++) allow[c] = 1L << (c - 'A' + 10);
        for (int c = 'a'; c <= 'z'; c++) allow[c] = 1L << (c - 'a' + 36);

        // Apply direct (non-transitive) single-step mappings
        for (char[] map : mappings) {
            allow[map[0]] |= 1L << encode(map[1]);
        }

        // 2. Flatten sub masks and s character codes for sequential cache access
        long[] subMask = new long[m];
        for (int j = 0; j < m; j++) {
            subMask[j] = allow[sub.charAt(j)];
        }

        byte[] sCode = new byte[n];
        for (int i = 0; i < n; i++) {
            sCode[i] = (byte) encode(s.charAt(i));
        }

        // 3. Slide window with boundary pre-checks and single-instruction bit tests
        int limit = n - m;
        int lastOffset = m - 1;
        long firstMask = subMask[0];
        long lastMask = subMask[lastOffset];

        for (int i = 0; i <= limit; i++) {
            if (((firstMask >>> sCode[i]) & 1L) == 0L ||
                ((lastMask >>> sCode[i + lastOffset]) & 1L) == 0L) {
                continue;
            }

            int j = 1;
            while (j < lastOffset && ((subMask[j] >>> sCode[i + j]) & 1L) != 0L) {
                j++;
            }
            if (j >= lastOffset) {
                return true;
            }
        }

        return false;
    }

    private int encode(char c) {
        if (c <= '9') return c - '0';
        if (c <= 'Z') return c - 'A' + 10;
        return c - 'a' + 36;
    }
}