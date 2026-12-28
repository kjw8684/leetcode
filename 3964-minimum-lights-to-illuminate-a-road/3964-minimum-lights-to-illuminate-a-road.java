class Solution {
    public int minLights(int[] lights) {
        int len = lights.length, count = 0;
        int[] bright = new int[len];

        for(int i = 0; i < len; i++) {
            if(lights[i] > 0) {
                bright[Math.max(0, i - lights[i])]++;
                int end = i + lights[i] + 1;

                if(end < len) {
                    bright[end]--;
                }
            }
        }

        int sum = 0;
        for(int i = 0; i < len - 1; i++) {
            sum += bright[i];
            if(sum < 1) {
                int end = i + 3;

                if(end < len) {
                    bright[end]--;
                }
                count++;
                sum++;
            }
        }

        if(sum + bright[len - 1] < 1) {
            count++;
        }

        return count;
    }
}