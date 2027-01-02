class Solution {
    public int secondHighest(String s) {
        boolean[] digit = new boolean[10];

        for(char cur : s.toCharArray()) {
            if(cur >= '0' && cur <= '9') {
                digit[cur - '0'] = true;
            }
        }

        boolean check = false;
        for(int i = 9; i >= 0; i--) {
            if(digit[i]) {
                if(check) {
                    return i;
                }
                else {
                    check = true;
                }
            }
        }

        return -1;
    }
}