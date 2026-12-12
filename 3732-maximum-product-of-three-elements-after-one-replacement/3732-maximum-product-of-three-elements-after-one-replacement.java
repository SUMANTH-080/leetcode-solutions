class Solution {
    public long maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;

        for (int num : nums) {
            int abs = num < 0 ? -num : num;
            if (abs >= max1) {
                max2 = max1;
                max1 = abs;
            } else if (abs > max2) {
                max2 = abs;
            }
        }

        return (long) max1 * max2 * 100_000L;
    }
}