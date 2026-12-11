class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int len = s.length(), tlen = t.length();
        if (len > tlen) {
            return false;
        }

        int a = -1, b = -1;

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            while (b + 1 < tlen && t.charAt(b + 1) != ch) {
                b++;
            }
            b = Math.min(a + 1, b + 1);

            while (a + 1 < tlen && t.charAt(a + 1) != ch) {
                a++;
            }
            a++;

            if (b >= tlen) {
                return false;
            }
        }

        return true;
    }
}