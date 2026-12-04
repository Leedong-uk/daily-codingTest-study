package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

public class 순위 {
    static class Solution{
        public int solution(int n , int[][] results){
            int answer = 0;
            ArrayDeque<Integer> q;

            HashMap<Integer, ArrayList<Integer>> winList = new HashMap<>();
            HashMap<Integer, ArrayList<Integer>> loseList = new HashMap<>();

            int[] result = new int[n];

            for(int i = 0; i<n; i++){
                winList.put(i, new ArrayList<>());
                loseList.put(i, new ArrayList<>());
            }

            for (int[] r : results){
                int from = r[0] -1;
                int to = r[1] -1;

                winList.get(from).add(to);
                loseList.get(to).add(from);
            }

            for(int i = 0 ; i< n ; i++){
                boolean[] visited = new boolean[n];
                q = new ArrayDeque<>();
                visited[i] = true;
                q.add(i);

                while(!q.isEmpty()){
                    int current = q.pop();

                    for(int next :winList.get(current)){
                        if(visited[next])
                            continue;
                        visited[next] = true;
                        result[next] +=1;
                        q.add(next);
                    }
                }
            }


            for(int i = 0 ; i< n ; i++){
                boolean[] visited = new boolean[n];
                q = new ArrayDeque<>();
                visited[i] = true;
                q.add(i);

                while(!q.isEmpty()){
                    int current = q.pop();

                    for(int next :loseList.get(current)){
                        if(visited[next])
                            continue;
                        visited[next] = true;
                        result[next] +=1;
                        q.add(next);
                    }
                }
            }

            for(int x : result ){
                if(x == n-1)
                    answer++;
            }


            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int n = 5;
        int[][] results = {{4, 3}, {4, 2}, {3, 2}, {1, 2}, {2, 5}};

        System.out.println(sol.solution(n, results));

    }

}
