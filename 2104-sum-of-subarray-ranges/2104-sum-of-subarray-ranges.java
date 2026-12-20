class Solution {
    public long subArrayRanges(int[] nums) {
        int len = nums.length;
        long answer = 0L;

        for(int i = 0; i < len; i++) {
            int min = nums[i], max = nums[i];
            for(int j = i + 1; j < len; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                answer += max - min;
            }
        }

        return answer;
    }
}