class Solution {
    public String replaceDigits(String s) {
        char before = 'a';
        StringBuilder sb = new StringBuilder();

        for(char cur : s.toCharArray()) {
            if(cur >= 'a' && cur <= 'z') {
                sb.append(cur);
                before = cur;
            }
            else {
                sb.append(shift(before, cur - '0'));
            }
        }

        return sb.toString();
    }

    private char shift(char target, int move) {
        return (char)('a' + (((target - 'a') + move) % 26));
    }
}