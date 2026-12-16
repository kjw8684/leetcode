class Solution {
    public int longestSubarray(int[] nums) {
        int len = nums.length, before = -1000000000, cur = 1, max = 1;

        for(int i = 1; i < len; i++) {
            if(before > nums[i]) {
                break;
            }
            else {
                cur++;
            }
            before = nums[i];
        }
        max = cur;
        cur = 1;
        before = nums[len - 1];

        for(int i = len - 2; i >= 0; i--) {
            if(before < nums[i]) {
                max = Math.max(max, cur + 1);
                break;
            }
            else {
                cur++;
            }
            before = nums[i];
        }
        max = Math.max(max, cur);
        cur = 1;
        before = nums[0];

        for(int i = 1; i < len; i++) {
            if(before > nums[i]) {
                // nums[i]를 바꾸는 경우
                int change = i + 1, tempbefore = before, count = 1;
                while(change < len && tempbefore <= nums[change]) {
                    count++;
                    tempbefore = nums[change];
                    change++;
                }
                max = Math.max(max, count + cur);

                // nums[i - 1]을 바꾸는 경우 (i == 1이면 왼쪽이 없어서 건너뜀)
                if(i >= 2 && nums[i - 2] <= nums[i]) {
                    int end = i + 1, right = 1;
                    while(end < len && nums[end - 1] <= nums[end]) {
                        right++;
                        end++;
                    }
                    max = Math.max(max, cur + right);
                }
                cur = 1;
            }
            else {
                cur++;
            }

            before = nums[i];
        }

        max = Math.max(max, cur);

        return max;
    }
}