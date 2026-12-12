class Solution {
    public long maxProduct(int[] nums) {
        long answer = 1L;
        int len = nums.length;

        for(int i = 0; i < len; i++) {
            nums[i] = Math.abs(nums[i]);
        }
        Arrays.sort(nums);

        answer = (long)nums[len - 1] * (long)nums[len - 2] * 100000;

        return answer;
    }
}