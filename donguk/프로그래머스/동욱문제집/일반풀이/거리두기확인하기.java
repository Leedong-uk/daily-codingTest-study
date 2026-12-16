package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

public class 거리두기확인하기 {
    static class Solution{
        public int[] solution(String[][] places){
            int[] answer = new int[places.length];

            for(int i = 0 ; i<answer.length; i++){
                String[] place = places[i];
                ArrayList<int[]> people = findPeople(place);
                if(bfs(people,place))
                    answer[i]= 1;
                else
                    answer[i] = 0;

            }

            return answer;
        }
        private boolean bfs(ArrayList<int[]> people, String[] place){
            ArrayDeque<int[]> q;
            boolean[][] visited;
            int[][] map;

            int[] dx = {0, 0, 1, -1};
            int[] dy = {1, -1, 0, 0};

            for(int[] p : people){
                q = new ArrayDeque<>();
                visited = new boolean[5][5];
                map = new int[5][5];

                int x  = p[0];
                int y = p[1];

                q.add(new int[] {x,y});
                visited[x][y]  = true;
                map[x][y] = 0;

                while(!q.isEmpty()){
                    int[] current = q.poll();
                    int currentX = current[0];
                    int currentY = current[1];
                    int value = map[currentX][currentY];

                    if(value >= 2)
                        continue;

                    for(int k=0; k<4; k++){
                        int nx = currentX + dx[k];
                        int ny = currentY + dy[k];

                        if( (0<= nx && nx<5) && (0<= ny && ny<5) ){
                            if(!visited[nx][ny] && place[nx].charAt(ny)!='X'){
                                char ch = place[nx].charAt(ny);

                                if(ch =='P'){
                                  return false;
                                } else{
                                    visited[nx][ny] = true;
                                    q.add(new int[]{nx,ny});
                                    map[nx][ny] = value+1;
                                }

                            }
                        }
                    }
                }
            }

            return true;
        }

        private ArrayList<int[]> findPeople (String[] place){
            int n = place.length;
            ArrayList<int[]> result = new ArrayList<>();

            for(int i = 0; i<n ; i++){
                for(int j=0; j<n; j++){
                    if(place[i].charAt(j) == 'P')
                        result.add(new int[]{i,j});
                }
            }

            return result;
        }
    }

    public static void main(String[]  args){
        Solution sol = new Solution();

        String[][] places = {
                  {"POOOP", "OXXOX", "OPXPX", "OOXOX", "POXXP"}
                , {"POOPX", "OXPXP", "PXXXO", "OXXXO", "OOOPP"}
                , {"PXOPX", "OXOXP", "OXPOX", "OXXOP", "PXPOX"}
                , {"OOOXX", "XOOOX", "OOOXX", "OXOOX", "OOOOO"}
                , {"PXPXP", "XPXPX", "PXPXP", "XPXPX", "PXPXP"}};

        System.out.println(Arrays.toString(sol.solution(places)));
    }
}