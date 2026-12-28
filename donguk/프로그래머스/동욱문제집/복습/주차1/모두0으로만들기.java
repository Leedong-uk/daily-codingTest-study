package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

public class 모두0으로만들기 {
    static class Solution{

        public long solution (int[] a , int[][]edges){
            long answer = 0;
            ArrayList<Integer> record = new ArrayList<>();
            HashMap<Integer,ArrayList<Integer>> linkedList = new HashMap<>();

            for(int i=0; i<a.length;i++)
                linkedList.putIfAbsent(i,new ArrayList<>());


            for(int[] edge : edges){
                int from = edge[0];
                int to = edge[1];

                linkedList.get(from).add(to);
                linkedList.get(to).add(from);
            }

            int[] parent = new int[a.length];
            boolean[] visited = new boolean[a.length];
            ArrayDeque<Integer> q = new ArrayDeque<>();

            q.add(0);
            visited[0] = true;

            while(!q.isEmpty()){
                int current = q.pop();
                record.add(current);

                for(int next:linkedList.get(current)){
                    if (visited[next])
                        continue;
                    visited[next] = true;
                    q.add(next);
                    parent[next] = current;
                }
            }

            for(int i= record.size()-1 ; i>0 ; i--){
                int current = record.get(i);
                int p = parent[current];
                a[p] += a[current];
                answer += Math.abs((long) a[current]);
            }

            return a[0]== 0 ? answer:-1;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] a1 = {-5,0,2,1,2};
        int[][] edges1 = {{0,1},{3,4},{2,3},{0,3}};

        int[] a2 = {0,1,0};
        int[][] edges2 = {{0,1},{1,2}};

        System.out.println(sol.solution(a1, edges1));
        System.out.println(sol.solution(a2, edges2));
    }

}
