package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;

public class 석유시추 {
    static class Solution{
        public int solution(int[][] land){
            int n = land.length;
            int m = land[0].length;

            int[] dx = {0,0,1,-1};
            int[] dy = {1, -1, 0, 0};

            ArrayDeque<int[]> q = new ArrayDeque<>();
            boolean[][] visited = new boolean[n][m];
            HashMap<Integer, Integer> dic = new HashMap<>();

            for(int i = 0 ; i<n; i++){
                for(int j=0; j<m; j++){
                    if(visited[i][j] || land[i][j] == 0)
                        continue;

                    HashSet<Integer> record = new HashSet<>();
                    q.add(new int[]{i,j});
                    visited[i][j] = true;
                    record.add(j);
                    int cnt = 1;

                    while(!q.isEmpty()){
                        int[] current = q.poll();
                        int x = current[0];
                        int y = current[1];


                        for( int k = 0; k<4; k++){
                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if( (0<= nx && nx< n) && (0<= ny && ny<m)){
                                if(!visited[nx][ny] && land[nx][ny] == 1){
                                    cnt++;
                                    visited[nx][ny] = true;
                                    q.add(new int[]{nx,ny});
                                    record.add(ny);
                                }
                            }
                        }
                    }

                    for(int x : record){
                        dic.putIfAbsent(x,0);
                        dic.put(x,dic.get(x)+cnt);
                    }

                }
            }

            int answer = Integer.MIN_VALUE;

            for(int key :dic.keySet()){
                int nowValue = dic.get(key);
                answer = Math.max(answer,nowValue);
            }


            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] land1 = {
                  {0, 0, 0, 1, 1, 1, 0, 0}
                , {0, 0, 0, 0, 1, 1, 0, 0}
                , {1, 1, 0, 0, 0, 1, 1, 0}
                , {1, 1, 1, 0, 0, 0, 0, 0}
                , {1, 1, 1, 0, 0, 0, 1, 1}};
        int[][] land2 = {
                  {1, 0, 1, 0, 1, 1}
                , {1, 0, 1, 0, 0, 0}
                , {1, 0, 1, 0, 0, 1}
                , {1, 0, 0, 1, 0, 0}
                , {1, 0, 0, 1, 0, 1}
                , {1, 0, 0, 0, 0, 0}
                , {1, 1, 1, 1, 1, 1}};

        System.out.println(sol.solution(land1));
        System.out.println(sol.solution(land2));
    }

}
