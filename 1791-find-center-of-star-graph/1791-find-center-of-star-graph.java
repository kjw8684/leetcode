class Solution {
    public int findCenter(int[][] edges) {
        int[] candidate = edges[0];

        if(edges[1][0] == candidate[0] || edges[1][1] == candidate[0]) {
            return candidate[0];
        }

        return candidate[1];
    }
}