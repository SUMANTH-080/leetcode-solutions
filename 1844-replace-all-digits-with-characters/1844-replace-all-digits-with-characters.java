class Solution {
    public String replaceDigits(String s) {
        if (s.length() <= 1) return s;

        char[] buf = s.toCharArray();
        for (int i = 1; i < buf.length; i += 2) {
            buf[i] = (char) (buf[i - 1] + buf[i] - '0');
        }

        return new String(buf);
    }
}