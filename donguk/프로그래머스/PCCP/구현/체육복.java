package donguk.프로그래머스.PCCP.구현;

import java.util.ArrayList;
import java.util.HashSet;

public class 체육복 {
    static class Solution{
        public int solution(int n, int[] lost, int[] reserve){
            int answer;
            answer = 0;
            HashSet<Integer> lostSet = new HashSet<>();
            boolean[] visited = new boolean[n+1];

            for(int l : lost){
                lostSet.add(l);
            }

            for(int r: reserve){
                if(lostSet.contains(r)){
                    lostSet.remove(r);
                    visited[r] = true;
                }
            }

            for(int r : reserve){
                if(!visited[r] && r-1>=1 && lostSet.contains(r-1)){
                    lostSet.remove(r-1);
                    visited[r] = true;
                    answer++;
                }else if (!visited[r] && r+1<=n && lostSet.contains(r+1)){
                    lostSet.remove(r+1);
                    visited[r] = true;
                    answer++;
                }
            }

            answer = n-lostSet.size();
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 5;
        int[] lost1 = {2,4};
        int[] reserve1 = {1,3,5};

        int n2 = 5;
        int[] lost2 = {2,4};
        int[] reserve2 = {3};

        int n3 = 3;
        int[] lost3 = {3};
        int[] reserve3 = {1};

        System.out.println(sol.solution(n1, lost1, reserve1));
        System.out.println(sol.solution(n2, lost2, reserve2));
        System.out.println(sol.solution(n3, lost3, reserve3));
    }
}
