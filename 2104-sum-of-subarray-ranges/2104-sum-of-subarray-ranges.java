class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] minStack = new int[n + 1];
        int[] maxStack = new int[n + 1];
        int minTop = -1;
        int maxTop = -1;

        long sumMin = 0;
        long sumMax = 0;

        for (int i = 0; i <= n; i++) {
            int cur = (i < n) ? nums[i] : Integer.MIN_VALUE;
            while (minTop >= 0 && (i == n || nums[minStack[minTop]] >= cur)) {
                int mid = minStack[minTop--];
                int left = (minTop >= 0) ? minStack[minTop] : -1;
                sumMin += (long) nums[mid] * (mid - left) * (i - mid);
            }
            minStack[++minTop] = i;

            int curMax = (i < n) ? nums[i] : Integer.MAX_VALUE;
            while (maxTop >= 0 && (i == n || nums[maxStack[maxTop]] <= curMax)) {
                int mid = maxStack[maxTop--];
                int left = (maxTop >= 0) ? maxStack[maxTop] : -1;
                sumMax += (long) nums[mid] * (mid - left) * (i - mid);
            }
            maxStack[++maxTop] = i;
        }

        return sumMax - sumMin;
    }
}