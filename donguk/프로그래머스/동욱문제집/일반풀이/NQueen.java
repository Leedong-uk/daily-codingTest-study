package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.HashSet;

public class NQueen {
    static class Solution{
        static int answer;

        static HashSet<Integer> usedX;
        static HashSet<Integer> usedY;
        static HashSet<Integer> cross1;
        static HashSet<Integer> cross2;

        public int solution(int n){
            answer = 0;
            usedX = new HashSet<>();
            usedY = new HashSet<>();
            cross1 = new HashSet<>();
            cross2 = new HashSet<>();

            go(n,n);
            return answer;
        }

        private void go(int n, int size) {
            if (n == 0) { answer++; return; }

            int i = size - n;
            for (int j = 0; j < size; j++) {
                if (usedY.contains(j) || cross1.contains(i + j) || cross2.contains(i - j))
                    continue;

                usedY.add(j); cross1.add(i + j); cross2.add(i - j);
                go(n - 1, size);
                usedY.remove(j); cross1.remove(i + j); cross2.remove(i - j);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n = 4;

        System.out.println(sol.solution(n));

    }
}
