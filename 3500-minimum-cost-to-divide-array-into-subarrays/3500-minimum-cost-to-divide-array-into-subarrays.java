class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        // 1. Prefix sums of nums (S) and cost (C) in flat primitive long[] arrays
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        // 2. Flat primitive monotonic deque (lower convex hull) over split points j in [0..n-1]
        int[] hull = new int[n + 1];
        int head = 0;
        int tail = 0;
        hull[tail++] = 0;

        long lk = k;
        for (int i = 1; i <= n; i++) {
            long si = prefNum[i];
            long ci = prefCost[i];
            long slope = si + lk;

            // Pop lines whose intersection with the next hull line is <= current query slope
            while (tail - head >= 2) {
                int j1 = hull[head];
                int j2 = hull[head + 1];
                if (eval(dp, prefCost, j1, slope) >= eval(dp, prefCost, j2, slope)) {
                    head++;
                } else {
                    break;
                }
            }

            int bestJ = hull[head];
            dp[i] = si * ci + lk * totalCost + eval(dp, prefCost, bestJ, slope);

            // Maintain lower hull convexity using exact __int128-equivalent cross-product check
            // (avoids 64-bit overflow when multiplying differences of dp and prefCost)
            if (i < n) {
                while (tail - head >= 2) {
                    int j1 = hull[tail - 2];
                    int j2 = hull[tail - 1];
                    if (isBadSlope(dp, prefCost, j1, j2, i)) {
                        tail--;
                    } else {
                        break;
                    }
                }
                hull[tail++] = i;
            }
        }

        return dp[n];
    }

    private long eval(long[] dp, long[] prefCost, int j, long slope) {
        return dp[j] - slope * prefCost[j];
    }

    private boolean isBadSlope(long[] dp, long[] prefCost, int j1, int j2, int j3) {
        long dx1 = prefCost[j2] - prefCost[j1];
        long dy1 = dp[j2] - dp[j1];
        long dx2 = prefCost[j3] - prefCost[j2];
        long dy2 = dp[j3] - dp[j2];
        return java.math.BigInteger.valueOf(dy1).multiply(java.math.BigInteger.valueOf(dx2))
                .compareTo(java.math.BigInteger.valueOf(dy2).multiply(java.math.BigInteger.valueOf(dx1))) >= 0;
    }
}