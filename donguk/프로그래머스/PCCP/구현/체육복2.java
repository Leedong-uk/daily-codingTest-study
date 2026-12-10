package donguk.프로그래머스.PCCP.구현;

import java.util.ArrayList;
import java.util.HashSet;

public class 체육복2 {
    static class Solution{
        static int answer;
        static int total;
        static ArrayList<Integer> reserveList;
        public int solution(int n, int[] lost, int[] reserve){
            answer=0;
            total = n;
            reserveList = new ArrayList<>();
            HashSet<Integer> lostSet = new HashSet<>();


            for(int l : lost){
                lostSet.add(l);
            }

            for(int r: reserve){
                if(lostSet.contains(r)){
                    lostSet.remove(r);
                    continue;
                }
                reserveList.add(r);
            }

            dfs(0,lostSet);


            return answer;
        }

        private void dfs(int cnt, HashSet<Integer> lostSet) {
            if(cnt == reserveList.size()){
                answer = Math.max(answer,total-lostSet.size());
                return;
            }

            HashSet<Integer> front = new HashSet<>(lostSet);
            HashSet<Integer> end = new HashSet<>(lostSet);
            HashSet<Integer> nothing = new HashSet<>(lostSet);
            int student = reserveList.get(cnt);

            front.remove(student-1);
            dfs(cnt+1,front);

            end.remove(student+1);
            dfs(cnt+1,end);

            dfs(cnt+1,nothing);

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
