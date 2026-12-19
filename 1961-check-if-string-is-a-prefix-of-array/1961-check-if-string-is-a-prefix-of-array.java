class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int pos = 0;

        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            int wLen = w.length();

            // Remaining characters in s are fewer than words[i]
            if (pos + wLen > n) {
                return false;
            }

            for (int j = 0; j < wLen; j++) {
                if (s.charAt(pos + j) != w.charAt(j)) {
                    return false;
                }
            }

            pos += wLen;
            if (pos == n) {
                return true;
            }
        }

        return false;
    }
}