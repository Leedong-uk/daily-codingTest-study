package donguk.프로그래머스.동욱문제집.일반풀이;

public class 점프와순간이동 {
    static class Solution {
        public int solution(int n){
            return go(n);
        }

        private int go(int current){
            if(current == 1)
                return 1;

            int step = 0;
            if(current%2 == 1)
                step+= go(current-1) +1;
            else
                step+= go(current/2);

            return step;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 5;
        int n2 = 6;
        int n3 = 5000;

        System.out.println(sol.solution(n1));
        System.out.println(sol.solution(n2));
        System.out.println(sol.solution(n3));

    }
}
