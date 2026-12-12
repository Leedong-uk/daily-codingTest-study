package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.HashMap;

/***
 * 배운점
 * 1. 사이클이 없는 트리는 어떤 노드에서 시작해도 모든 노드를 탐색할 수 있다.
 *    따라서 반드시 루트 노드에서 시작할 필요는 없다
 *
 * 2. 트리 DFS에서는 visited 배열을 사용하지 않아도 된다.
 *    사이클이 없기 떄문에 현재 노드에서 부모 노드로 되돌아가는 경우만 제외하면
 *    나머지 인접 노드는 모두 자식 방향으로 탐색 할 수 있다
 *    따라서 parent 를 이용해 부모 노드만 제외하면 된다
 */
public class 전력망둘로나누기 {
    static class Solution{
        static HashMap<Integer,Integer> dic;
        static HashMap<Integer, ArrayList<Integer>> linkedList;
        public int solution (int n, int[][] wires){
            int answer = Integer.MAX_VALUE;
            dic = new HashMap<>();
            linkedList = new HashMap<>();

            for(int i=1 ; i<n+1; i++){
                linkedList.putIfAbsent(i,new ArrayList<>());
                dic.put(i,0);
            }

            for(int[] w: wires){
                int from = w[0];
                int to = w[1];

                linkedList.get(from).add(to);
                linkedList.get(to).add(from);
            }

            dfs(-1,1);

            for(int x : dic.keySet()){
                int x1 = n-dic.get(x);
                int x2 = dic.get(x);

                int newValue = Math.abs(x1-x2);
                answer = Math.min(newValue,answer);
            }


            return answer;
        }

        private int dfs (int parent , int current){
            int tmp = 0;

            for(int next: linkedList.get(current)){
                if(next == parent)
                    continue;
                tmp += dfs(current,next);
            }

            dic.put(current,tmp+1);
            return tmp+1;
        }


    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 9;
        int[][] wires1 = {{1,3},{2,3},{3,4},{4,5},{4,6},{4,7},{7,8},{7,9}};

        int n2 = 4;
        int[][] wires2 = {{1,2},{2,3},{3,4}};

        int n3 = 7;
        int[][] wires3 = {{1,2},{2,7},{3,7},{3,4},{4,5},{6,7}};

        System.out.println(sol.solution(n1,wires1));
        System.out.println(sol.solution(n2,wires2));
        System.out.println(sol.solution(n3,wires3));
    }
}
