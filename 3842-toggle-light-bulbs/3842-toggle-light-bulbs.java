class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for(Integer bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> answer = new ArrayList<>();

        for(int i = 1; i < 101; i++) {
            if(on[i]) {
                answer.add(i);
            }
        }

        return answer;
    }
}