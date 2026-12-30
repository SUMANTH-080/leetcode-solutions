class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;

        // Power-of-two open-addressing table mapping each unique string to its first index in arr
        int cap = 1;
        while (cap < (n << 1)) {
            cap <<= 1;
        }
        int mask = cap - 1;

        int[] head = new int[cap];     // 0 = empty, else (firstIndex + 1)
        int[] count = new int[n];     // occurrence count per first-seen slot

        for (int i = 0; i < n; i++) {
            String s = arr[i];
            int h = mix(s.hashCode()) & mask;

            while (true) {
                int entry = head[h];
                if (entry == 0) {
                    head[h] = i + 1;
                    count[i] = 1;
                    break;
                }
                int firstIdx = entry - 1;
                if (arr[firstIdx].equals(s)) {
                    count[firstIdx]++;
                    break;
                }
                h = (h + 1) & mask;
            }
        }

        int seen = 0;
        for (int i = 0; i < n; i++) {
            if (count[i] == 1) {
                seen++;
                if (seen == k) {
                    return arr[i];
                }
            }
        }

        return "";
    }

    private static int mix(int h) {
        h ^= (h >>> 16);
        h *= 0x7feb352d;
        h ^= (h >>> 15);
        h *= 0x846ca68b;
        h ^= (h >>> 16);
        return h;
    }
}
