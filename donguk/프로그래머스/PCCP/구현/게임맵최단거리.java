package donguk.프로그래머스.PCCP.구현;

import java.util.ArrayDeque;

public class 게임맵최단거리 {
    static class Solution{
        public int solution(int[][] maps){
            int answer = 0;
            int n = maps.length;
            int m = maps[0].length;

            int[][] dic = new int[n][m];
            boolean[][] visited = new boolean[n][m];
            int[] dx = {0,0,1,-1};
            int[] dy = {1,-1,0,0};
            ArrayDeque<int[]> q = new ArrayDeque<>();

            if(maps[0][0]==0)
                return -1;

            q.add(new int[]{0,0});
            visited[0][0] = true;

            while(!q.isEmpty()){
                int[] current = q.poll();
                int x = current[0];
                int y = current[1];
                int value = dic[x][y];

                for(int k=0;k<4;k++){
                    int nx = x + dx[k];
                    int ny = y + dy[k];

                    if(0<= nx && nx< n && 0<= ny && ny <m){
                        if(!visited[nx][ny] && maps[nx][ny] == 1){
                            visited[nx][ny] = true;
                            dic[nx][ny] = value+1;
                            q.add(new int[]{nx,ny});
                        }
                    }
                }

            }
            if(dic[n-1][m-1] == 0)
                answer = -1;
            else
                answer = dic[n-1][m-1]+1;

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] maps1 = {{1,0,1,1,1},{1,0,1,0,1},{1,0,1,1,1},{1,1,1,0,1},{0,0,0,0,1}};
        int[][] maps2 = {{1,0,1,1,1},{1,0,1,0,1},{1,0,1,1,1},{1,1,1,0,0},{0,0,0,0,1}};

        System.out.println(sol.solution(maps1));
        System.out.println(sol.solution(maps2));
    }
}
