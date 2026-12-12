package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

public class 무인도여행 {
    static class Solution{
        public int[] solution(String[] maps){
            int[] answer;
            ArrayDeque<int[]> q;
            ArrayList<Integer> result = new ArrayList<>();
            int n = maps.length;
            int m = maps[0].length();
            boolean[][] visited = new boolean[n][m];
            int[] dx = {0,0,1,-1};
            int[] dy = {1,-1,0,0};

            for(int i = 0; i<n; i++){
                for(int j = 0 ; j<m ; j++){
                    if(visited[i][j])
                        continue;

                    if(maps[i].charAt(j) =='X')
                        continue;

                    q = new ArrayDeque<>();
                    int total = 0;

                    q.add(new int[]{i,j});
                    visited[i][j] = true;

                    while(!q.isEmpty()){
                        int[] current = q.poll();
                        int x = current[0];
                        int y = current[1];
                        total += maps[x].charAt(y) -'0';

                        for(int k =0; k<4; k++){
                            int nx = x+dx[k];
                            int ny = y+dy[k];

                            if((0<= nx && nx < n) && (0<= ny && ny<m)){
                                if(maps[nx].charAt(ny)!= 'X' && !visited[nx][ny]){
                                    visited[nx][ny] = true;
                                    q.add(new int[]{nx,ny});
                                }
                            }
                        }
                    }

                    result.add(total);
                }
            }

            if(result.isEmpty())
                return new int[]{-1};
            result.sort((a,b)->a-b);
            answer = new int[result.size()];

            for(int i =0; i<answer.length; i++){
                answer[i] = result.get(i);
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[] maps1 = {"X591X","X1X5X","X231X", "1XXX1"};
        String[] maps2 = {"XXX","XXX","XXX"};

        System.out.println(Arrays.toString(sol.solution(maps1)));
        System.out.println(Arrays.toString(sol.solution(maps2)));
    }
}
