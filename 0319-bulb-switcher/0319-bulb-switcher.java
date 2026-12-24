class Solution {
    public int bulbSwitch(int n) {
        //전구를 토글하는 위치는 결국 그 전구 i의 약수들에 지날갈때이다.
        //그러므로 약수의 종류가 홀수인 것만 불이 켜지고 나머지는 불이 꺼진다.
        //여기서 구하는 방법이 나온다, 모든 약수들은 자신과 곱했을때 i의 값이 나오는 짝이 있다, 35를 예로 들면, 1 35, 5 7 이런 식으로 짝이 존재한다, 이런 짝만이 존재하면 결국 약수의 종류는 짝수, 토글되는 횟수도 짝수이므로 불은 꺼진다.
        //근데 여기서 종류 하나만으로 i를 만들수 있는 숫자들이 존재한다, 그것이 제곱근이 정수인 숫자이다, 7 * 7 = 49.
        //그러므로 1 ~ n까지 가면서 그 모든 수를 Math.sqrt(i) 값을 구한 후에 그 값이 정수인지 확인하고 정수이면 int count에 값을 추가하면 된다.

        int count = 0;

        for(int i = 1; i <= n; i++) {
            double cur = Math.sqrt(i);
            if(Double.isFinite(cur) && cur == Math.floor(cur)) {
                count++;
            }
        }

        return count;
    }
}