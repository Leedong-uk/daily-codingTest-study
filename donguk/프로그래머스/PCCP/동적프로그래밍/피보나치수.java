package donguk.프로그래머스.PCCP.동적프로그래밍;

public class 피보나치수 {
    static class Solution {
        public int solution (int n) {
            int answer = 0;
            int[] dp = new int[100001];
            dp[0] = 0;
            dp[1] = 1;

            for(int i = 2; i<100001; i++){
                dp[i] = (dp[i - 2] + dp[i - 1]) % 1234567;
            }
            answer = dp[n];
            return answer;
        }
    }

    public static void main (String[] args){
        Solution sol = new Solution();

        int n1 = 3;
        int n2 = 5;

        System.out.println(sol.solution(n1));
        System.out.println(sol.solution(n2));
    }
}
