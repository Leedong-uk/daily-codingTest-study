package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;


public class 피로도 {
    static class Solution{
        static ArrayList<int[]> dic;
        public int solution(int k , int[][] dungeons){
            int answer = Integer.MIN_VALUE;
            int[] indexes = new int[dungeons.length];
            dic = new ArrayList<>();
            boolean[] visited = new boolean [dungeons.length];

            for(int i = 0 ; i<dungeons.length; i++){
                indexes[i] = i;
            }

            perm(0, new int[dungeons.length],visited,indexes);

            for(int[] tmp: dic){
                int health = k;
                int cnt = 0;
                for(int index : tmp){
                    int required = dungeons[index][0];
                    int cost = dungeons[index][1];

                    if(health<= 0 || health < required)
                        continue;
                    else{
                        health-=cost;
                        cnt++;
                    }
                }
                answer = Math.max(cnt,answer);
            }

            return answer;
        }

        private void perm (int cnt, int[] tmp , boolean[] visited,int[] indexes){
            if(cnt == indexes.length){
                int[] clone = tmp.clone();
                dic.add(clone);
                return;
            }

            for(int i =0; i<indexes.length;i++){
                if(visited[i])
                    continue;
                visited[i] = true;
                tmp[cnt] = indexes[i];
                perm(cnt+1,tmp,visited,indexes);
                visited[i] = false;
            }

        }
    }

    public static void main (String[] args){
        Solution sol = new Solution();

        int k  = 80;
        int[][] dungeons = {{80,20},{50,40},{30,10}};

        System.out.println(sol.solution(k,dungeons));
    }
}
