package donguk.프로그래머스.복습;

import java.util.ArrayList;
import java.util.Arrays;

public class 하노이의탑 {
    static class Solution{
        static ArrayList<int[]> record;
        public int[][] solution(int n){
            int[][] answer = {};
            record = new ArrayList<>();
            dfs(1,3,n,record);
            return record.toArray(new int[record.size()][2]);
        }

        private void dfs(int from , int to , int number, ArrayList<int[]> record){
            if(number == 1){
                int[] tmp = new int[]{from,to};
                record.add(tmp);
                return;
            }

            int empty = 6-from-to;

            dfs(from,empty,number-1,record);
            dfs(from,to,1,record);
            dfs(empty,to,number-1,record);

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n = 2;

        System.out.println(Arrays.deepToString(sol.solution(n)));
    }
}
