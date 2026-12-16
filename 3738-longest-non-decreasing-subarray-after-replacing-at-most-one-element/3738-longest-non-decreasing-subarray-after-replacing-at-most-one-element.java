class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // 1. right[i] = length of longest non-decreasing subarray starting at index i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = nums[i] <= nums[i + 1] ? right[i + 1] + 1 : 1;
        }

        int ans = right[0];
        if (ans == n) return n;

        // 2. Stream left run length in a single scalar register while evaluating replacement at i
        int left = 1;
        int last = n - 1;

        // Index 0: replacing nums[0] extends into right[1]
        if (1 + right[1] > ans) ans = 1 + right[1];

        for (int i = 1; i < last; i++) {
            int candidate;
            if (nums[i - 1] <= nums[i + 1]) {
                // Bridge left run and right run through replaced element at i
                candidate = left + 1 + right[i + 1];
            } else {
                // Cannot bridge both sides; pick the stronger side plus replaced element i
                candidate = (left > right[i + 1] ? left : right[i + 1]) + 1;
            }
            if (candidate > ans) ans = candidate;

            // Advance left run length ending at index i for subsequent iterations
            left = nums[i] >= nums[i - 1] ? left + 1 : 1;
        }

        // Index n - 1: replacing nums[n - 1] extends left run ending at n - 2
        if (left + 1 > ans) ans = left + 1;

        return ans;
    }
}