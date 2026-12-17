class Solution {
    public int longestArithmetic(int[] nums) {
        int len = nums.length, max = 0;
        int[] next = new int[len];
        int[] left = new int[len];   // i에서 끝나는 가장 긴 등차 부분배열 길이
        int[] right = new int[len];  // i에서 시작하는 가장 긴 등차 부분배열 길이

        for(int i = 1; i < len; i++) {
            next[i] = nums[i] - nums[i - 1];
        }

        left[0] = 1;
        left[1] = 2;
        for(int i = 2; i < len; i++) {
            left[i] = next[i] == next[i - 1] ? left[i - 1] + 1 : 2;
        }

        right[len - 1] = 1;
        right[len - 2] = 2;
        for(int i = len - 3; i >= 0; i--) {
            right[i] = next[i + 1] == next[i + 2] ? right[i + 1] + 1 : 2;
        }

        // nums[i]를 바꾸는 경우를 전부 확인
        for(int i = 0; i < len; i++) {
            int cur = 1;

            // 앞쪽 등차수열을 i까지 연장
            if(i > 0) {
                cur = Math.max(cur, left[i - 1] + 1);
            }

            // 뒤쪽 등차수열을 i까지 연장
            if(i < len - 1) {
                cur = Math.max(cur, right[i + 1] + 1);
            }

            // 앞/뒤 수열을 nums[i]를 바꿔서 이어 붙이는 경우
            if(i > 0 && i < len - 1) {
                int gap = nums[i + 1] - nums[i - 1];

                if(gap % 2 == 0) {
                    int diff = gap / 2;
                    int l = (left[i - 1] >= 2 && next[i - 1] == diff) ? left[i - 1] : 1;
                    int r = (right[i + 1] >= 2 && next[i + 2] == diff) ? right[i + 1] : 1;

                    cur = Math.max(cur, l + 1 + r);
                }
            }

            max = Math.max(max, cur);
        }

        return max;
    }
}