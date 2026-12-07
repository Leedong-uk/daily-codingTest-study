package donguk.프로그래머스.PCCP.구현;

import java.util.ArrayDeque;

public class 네트워크 {
    static class Solution{
        public int solution(int n, int[][] computers){
            int answer = 0;
            ArrayDeque<Integer> q = new ArrayDeque<>();
            boolean[] visited = new boolean[computers.length];

            for(int i = 0; i<computers.length; i++){
                if(visited[i])
                    continue;

                visited[i] = true;
                q.add(i);
                answer++;

                while(!q.isEmpty()){
                    int current = q.poll();

                    for(int j = 0 ; j<computers.length; j++){
                        if(j == current)
                            continue;
                        if(computers[current][j] == 1 && !visited[j]){
                            visited[j] = true;
                            q.add(j);
                        }

                    }

                }
            }


            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();
        int n1 = 3;
        int[][] computers1 = {{1,1,0},{1,1,0},{0,0,1}};

        int n2 = 3;
        int[][] computers2 = {{1,1,0},{1,1,1},{0,1,1}};

        System.out.println(sol.solution(n1,computers1));
        System.out.println(sol.solution(n2,computers2));
    }
}
