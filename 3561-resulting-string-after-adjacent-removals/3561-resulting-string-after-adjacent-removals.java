class Solution {
    public String resultingString(String s) {
        int len = s.length(), cur = s.charAt(0) - 'a';
        Deque<Integer> top = new ArrayDeque<>();
        Deque<Integer> str = new ArrayDeque<>();

        for(int i = 1; i < len; i++) {
            str.offerLast(s.charAt(i) - 'a');
        }

        while(!str.isEmpty()) {
            int peek = str.peekFirst();
            while(!str.isEmpty() && (Math.abs(cur - peek) == 1 || (cur == 0 && peek == 25) || (cur == 25 && peek == 0))) {
                str.pollFirst();
                if(str.isEmpty()) {
                    cur = -1;
                    break;
                }
                if(top.isEmpty()) {
                    cur = str.pollFirst();
                    if(str.isEmpty()) {
                        peek = -1;
                        break;
                    }
                    peek = str.peekFirst();
                    continue;
                }
                cur = top.pollLast();
                peek = str.peekFirst();
            }
            if(cur == -1) {
                break;
            }
            top.offerLast(cur);
            cur = peek;
            str.pollFirst();
        }

        StringBuilder sb = new StringBuilder();

        while(!top.isEmpty()) {
            sb.append((char)('a' + top.pollFirst()));
        }

        if(cur != -1) {
            sb.append((char)('a' + cur));
        }

        return sb.toString();
    }
}