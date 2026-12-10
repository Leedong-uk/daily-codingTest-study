package donguk.프로그래머스.PCCP.동적프로그래밍;

public class 등굣길 {
    static class Solution{
        public int solution (int m, int n, int[][]puddles){
            int answer = 0;
            int[][] dp = new int[n][m];
            dp[0][0] = 1;

            for (int[] p : puddles) {
                int x = p[0]-1;
                int y = p[1]-1;
                dp[y][x] = -2;
            }

            for(int i = 0 ; i<m ; i++){
                if(dp[0][i] == -2)
                    break;
                dp[0][i] = 1;
            }

            for (int i = 0; i < n; i++) {
                if(dp[i][0] == -2)
                    break;
                dp[i][0] = 1;
            }

            for(int i = 1 ; i<n ; i++){
                for(int j = 1 ; j<m; j++){
                    if (dp[i][j] == -2)
                        continue;
                    else if(dp[i-1][j] == -2 && dp[i][j-1] == -2)
                        dp[i][j] = 0;
                    else if (dp[i-1][j]== -2)
                        dp[i][j] = dp[i][j-1]%1000000007;
                    else if(dp[i][j-1]== -2)
                        dp[i][j] = dp[i-1][j]%1000000007;
                    else
                        dp[i][j] = (dp[i-1][j] + dp[i][j-1])%1000000007;
                }
            }

            answer = dp[n-1][m-1];
            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int m = 4;
        int n = 3;
        int[][] puddles = {{2,2}};

        System.out.println(sol.solution(m, n, puddles));
    }
}
