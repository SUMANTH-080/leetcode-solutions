class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // 1. right[i] = length of longest arithmetic subarray starting at index i
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        int ans = 3;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            if (right[i] > ans) ans = right[i];
        }

        // 2. Stream left run length & difference in scalar registers while testing replacement at i
        int leftLen = 1;
        int leftDiff = 0;

        // Changing nums[0] extends the run starting at index 1
        if (right[1] + 1 > ans) ans = right[1] + 1;

        int last = n - 1;
        for (int i = 1; i < last; i++) {
            int lVal = nums[i - 1];
            int rVal = nums[i + 1];

            // Extend left run only
            if (leftLen + 1 > ans) ans = leftLen + 1;

            // Extend right run only
            if (right[i + 1] + 1 > ans) ans = right[i + 1] + 1;

            // Bridge lVal and rVal across replaced element at i when (rVal - lVal) is even
            int span = rVal - lVal;
            if ((span & 1) == 0) {
                int d = span >> 1;
                int lCount = (i >= 2 && leftDiff == d) ? leftLen : 1;
                int rCount = (i + 2 < n && (nums[i + 2] - rVal) == d) ? right[i + 1] : 1;
                int bridged = lCount + 1 + rCount;
                if (bridged > ans) ans = bridged;
            }

            // Advance left arithmetic run ending at index i
            int curDiff = nums[i] - lVal;
            if (i >= 2 && curDiff == leftDiff) {
                leftLen++;
            } else {
                leftLen = 2;
                leftDiff = curDiff;
            }
        }

        // Changing nums[n - 1] extends the run ending at n - 2
        if (leftLen + 1 > ans) ans = leftLen + 1;

        return ans;
    }
}