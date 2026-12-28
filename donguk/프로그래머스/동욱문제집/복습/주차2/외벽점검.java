package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.ArrayList;
import java.util.Arrays;

public class 외벽점검 {
    static class Solution {
        ArrayList<int[]> record;
        public int solution(int n , int[] weak , int[] dist){
            int answer= Integer.MAX_VALUE;
            record= new ArrayList<>();

            int length = weak.length;
            int[] extended = new int[length * 2];

            for(int i=0; i< length; i++){
                extended[i] = weak[i];
                extended[i+length] = weak[i]+n;
            }

            perm(0, dist.length, new boolean[dist.length], new int[dist.length]);

            for(int[] r : record){
                for(int start = 0; start<weak.length; start++){
                    int distIdx = 0;
                    int num = 1 ;
                    int endPoint = dist[r[distIdx]] + extended[start];

                    for(int j=start; j<start+length; j++) {
                        if (endPoint < extended[j]) {
                            distIdx++;
                            num++;

                            if(distIdx>=r.length) {
                                num = Integer.MAX_VALUE;
                                break;
                            }
                            endPoint = dist[r[distIdx]] + extended[j];
                        }
                    }

                    answer= Math.min(answer,num);

                }
            }


            return answer == Integer.MAX_VALUE ? -1 : answer;
        }

        private void perm(int cnt ,int n , boolean[] visited, int[] tmp){
            if(cnt == n){
                int[] clone = tmp.clone();
                record.add(clone);
                return;
            }

            for(int i =0;i<n; i++){
                if(visited[i])
                    continue;
                visited[i] = true;
                tmp[cnt] = i;

                perm(cnt + 1, n, visited, tmp);

                visited[i] = false;
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 12;
        int[] weak1 = {1, 5, 6, 10};
        int[] dist1 = {1, 2, 3, 4};

        int n2 = 12;
        int[] weak2 = {1, 3, 4, 9, 10};
        int[] dist2 = {3, 5, 7};

        System.out.println(sol.solution(n1, weak1, dist1));
        System.out.println(sol.solution(n2, weak2, dist2));
    }
}