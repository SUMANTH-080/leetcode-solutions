import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        long maskLow = 0L;  // bits 1..63
        long maskHigh = 0L; // bits 64..100 (shifted by -64)

        for (int i = 0, n = bulbs.size(); i < n; i++) {
            int b = bulbs.get(i);
            if (b < 64) {
                maskLow ^= (1L << b);
            } else {
                maskHigh ^= (1L << (b - 64));
            }
        }

        int totalOn = Long.bitCount(maskLow) + Long.bitCount(maskHigh);
        List<Integer> ans = new ArrayList<>(totalOn);

        while (maskLow != 0L) {
            int bit = Long.numberOfTrailingZeros(maskLow);
            ans.add(bit);
            maskLow &= (maskLow - 1L);
        }

        while (maskHigh != 0L) {
            int bit = Long.numberOfTrailingZeros(maskHigh);
            ans.add(bit + 64);
            maskHigh &= (maskHigh - 1L);
        }

        return ans;
    }
}