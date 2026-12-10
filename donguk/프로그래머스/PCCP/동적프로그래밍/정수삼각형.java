package donguk.프로그래머스.PCCP.동적프로그래밍;

public class 정수삼각형 {
    static class Solution{
        public int solution(int[][] triangle){
            int answer = Integer.MIN_VALUE;
            int max = triangle.length;
            int[][] dp = new int[max][max];
            dp[0][0] = triangle[0][0];

            for(int i = 1 ; i<max; i++){
                int[] curTriangle = triangle[i];

                dp[i][0] = triangle[i][0] + dp[i-1][0];

                for(int j=1; j<curTriangle.length;j++){
                    dp[i][j] = triangle[i][j] +Math.max(dp[i-1][j],dp[i-1][j-1]);
                }
            }

            for(int i = 0; i<max ; i++){
                answer = Math.max(answer, dp[max - 1][i]);
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] triangle = {{7}, {3, 8}, {8, 1, 0}, {2, 7, 4, 4}, {4, 5, 2, 6, 5}};

        System.out.println(sol.solution(triangle));

    }
}
