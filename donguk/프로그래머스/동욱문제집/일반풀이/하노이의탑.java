package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.Arrays;

public class 하노이의탑 {
    static class Solution{
        ArrayList<int[]> record;

        public int[][] solution(int n){
            record = new ArrayList<>();
            hanoi(1,3,n);
            return record.toArray(new int[record.size()][]);
        }

        private void hanoi (int from , int to , int n){
            if(n == 1){
                record.add(new int[]{from , to});
                return;
            }
            int empty = 6-from-to;

            hanoi(from,empty,n-1);
            hanoi(from,to,1);
            hanoi(empty,to,n-1);

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n =2;

        System.out.println(Arrays.deepToString(sol.solution(n)));
    }
}
