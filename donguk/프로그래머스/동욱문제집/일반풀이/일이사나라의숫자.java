package donguk.프로그래머스.동욱문제집.일반풀이;

public class 일이사나라의숫자 {
    static class Solution{
        static String answer;
        static int step;
        Character[] words;
        public String solution(int n){
            answer = "";
            words = new Character[]{'1','2','4'};
            step = 0 ;

            int max = 50000000;

            for(int i= 1; i<max+1; i++){

                if(perm(0,i,new StringBuilder(),n))
                    return answer;
            }

            return answer;
        }

        private boolean perm(int cnt, int r,StringBuilder sb ,int target){
            if(cnt == r){
                step++;
                if(step== target){
                    answer = sb.toString();
                    return true;
                }

                return false;
            }

            for(int i =0; i<3; i++){

                sb.append(words[i]);

                if(perm(cnt+1,r,sb,target))
                    return true;

                sb.deleteCharAt(sb.length()-1);
            }

            return false;

        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 =1;
        int n2 = 2;
        int n3 = 3;
        int n4 = 4;

//        System.out.println(sol.solution(n1));
//        System.out.println(sol.solution(n2));
//        System.out.println(sol.solution(n3));
        System.out.println(sol.solution(n4));

    }
}
