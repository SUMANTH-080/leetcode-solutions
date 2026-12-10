class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;

        // 1. Find the tight upper bound to avoid over-allocating on small-value inputs
        int maxVal = 0;
        for (int num : nums) {
            if (num > maxVal) maxVal = num;
        }
        for (int[] op : operations) {
            if (op[1] > maxVal) maxVal = op[1];
        }

        // 2. Direct-address table mapping active values to their current index in nums
        int[] pos = new int[maxVal + 1];
        for (int i = 0; i < n; i++) {
            pos[nums[i]] = i;
        }

        // 3. Apply replacements in-place with O(1) array indexing
        for (int[] op : operations) {
            int idx = pos[op[0]];
            int nextVal = op[1];
            nums[idx] = nextVal;
            pos[nextVal] = idx;
        }

        return nums;
    }
}