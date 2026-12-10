package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class 섬연결하기 {
    static class Solution{
        public int solution(int n , int[][] costs){
            int answer = 0;
//            후보 노드 중에서 cost 가장 낮은걸 꺼내야 한다? -> PrioirtyQueue 이용 해야한다
//            시작 노드 -> 노드 별로 Priority?
            HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();
            PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);
            boolean[] visited = new boolean[n];

            for(int[]cost : costs){
                int from = cost[0];
                int to = cost[1];
                int value = cost[2];
                int[] tmp = new int[] {to,value};

                map.putIfAbsent(from,new ArrayList<>());
                map.putIfAbsent(to, new ArrayList<>());

                map.get(from).add(tmp);
                map.get(to).add(new int[]{from, value});

            }
            visited[0] = true;
            int visitedCount = 1;

            pq.addAll(map.get(0));

            while(visitedCount< n){
                int[] next = pq.poll();

                int node = next[0];
                int value = next[1];

                if(visited[node])
                    continue;

                visited[node] = true;
                visitedCount++;
                answer += value;

                for(int[] nextNode: map.get(node)){
                    if(visited[nextNode[0]])
                        continue;
                    pq.add(nextNode);
                }
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n = 4;
        int[][] costs = {{0,1,1},{0,2,2},{1,2,5},{1,3,1},{2,3,8}};

        System.out.println(sol.solution(n,costs));

    }
}
