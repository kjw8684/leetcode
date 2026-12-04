class Solution {
    public int firstMatchingIndex(String s) {
        int len = s.length(), half = len / 2;

        for(int i = 0; i <= half; i++) {
            if(s.charAt(i) == s.charAt(len - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}