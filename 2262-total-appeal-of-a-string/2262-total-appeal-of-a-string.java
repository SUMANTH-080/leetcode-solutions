class Solution {
    public long appealSum(String s) {
        int n = s.length();
        // Store (lastIndex + 1) so default 0 represents "never seen" (-1)
        int[] lastPlusOne = new int[26];
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int prevPlusOne = lastPlusOne[c];
            ans += (long) ((i + 1) - prevPlusOne) * (n - i);
            lastPlusOne[c] = i + 1;
        }

        return ans;
    }
}