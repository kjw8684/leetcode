import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int answer = 0;
		int[] alpha = new int[26];

		for(char cur : s.toCharArray()) {
			alpha[cur - 'a']++;
		}

		Arrays.sort(alpha);

		for(int i = 25 - k; i >= 0; i--) {
			answer += alpha[i];
			if(alpha[i] == 0) {
				break;
			}
		}

		return answer;
    }
}
