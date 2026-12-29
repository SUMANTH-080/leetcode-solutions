import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            prereq[v] |= (1 << u);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        int fullMask = size - 1;
        for (int mask = 0; mask < fullMask; mask++) {
            int base = dp[mask];
            if (base < 0) continue;

            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                int bit = 1 << i;
                if ((mask & bit) != 0) continue;
                int need = prereq[i];
                if ((mask & need) == need) {
                    int nextMask = mask | bit;
                    int cand = base + score[i] * pos;
                    if (cand > dp[nextMask]) {
                        dp[nextMask] = cand;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}