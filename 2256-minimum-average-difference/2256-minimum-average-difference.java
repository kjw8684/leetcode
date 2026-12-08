class Solution {
    public int minimumAverageDifference(int[] nums) {
        int len = nums.length, index = 0;
        long leftcount = 0, rightcount = len, leftsum = 0, rightsum = 0, min = Long.MAX_VALUE;

        for(int num : nums) {
            rightsum += num;
        }

        for(int i = 0; i < len - 1; i++) {
            leftsum += nums[i];
            leftcount++;
            rightsum -= nums[i];
            rightcount--;

            long cur = leftsum / leftcount - rightsum / rightcount;

            if(cur < 0) {
                cur *= -1;
            }

            if(min > cur) {
                min = cur;
                index = i;
            }
        }
        leftsum += nums[len - 1];

        if(leftsum / len < min) {
            return len - 1;
        }

        return index;
    }
}