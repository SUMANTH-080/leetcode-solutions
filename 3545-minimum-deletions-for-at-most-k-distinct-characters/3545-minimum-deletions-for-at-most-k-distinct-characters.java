class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int mask = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            freq[idx]++;
            mask |= 1 << idx;
        }

        int distinct = Integer.bitCount(mask);
        if (distinct <= k) {
            return 0;
        }

        // Bucket positive counts (max possible frequency is n) to pick the rarest (distinct - k)
        int[] bucket = new int[n + 1];
        for (int i = 0; i < 26; i++) {
            int f = freq[i];
            if (f > 0) {
                bucket[f]++;
            }
        }

        int toRemove = distinct - k;
        int deletions = 0;
        for (int f = 1; f <= n && toRemove > 0; f++) {
            int count = bucket[f];
            if (count == 0) continue;
            int take = count < toRemove ? count : toRemove;
            deletions += take * f;
            toRemove -= take;
        }

        return deletions;
    }
}