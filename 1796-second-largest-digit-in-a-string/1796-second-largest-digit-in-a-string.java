class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;

        for (int i = 0, n = s.length(); i < n; i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int d = c - '0';
                if (d > max1) {
                    max2 = max1;
                    max1 = d;
                } else if (d < max1 && d > max2) {
                    max2 = d;
                }
            }
        }

        return max2;
    }
}