package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.HashSet;

public class 예상대진표 {
    static class Solution{
        static HashSet<Integer> targetGroup;
        static int answer;

        public int solution(int n, int a, int b){
            answer  =Integer.MAX_VALUE;
            targetGroup = new HashSet<>();

            targetGroup.add(a-1);
            targetGroup.add(b-1);

            int step = 0 ;
            int tmp = n;
            while(tmp>1){
                tmp /=2;
                step++;
            }
            System.out.println(tmp);

            go(0,n-1,n,step);
            return answer;
        }

        private int go(int start , int end , int size , int step){
//            종료 조건
            if(size == 2){
                if(targetGroup.contains(start) && targetGroup.contains(end)){
                    answer = Math.min(answer,step);
                    return start;
                }else if (targetGroup.contains(start)){
                    return start;
                }else if (targetGroup.contains(end)){
                    return end;
                }else{
                    return start;
                }
            }

//            재귀
            int leftWinner =  go(start,(start+end)/2,size/2,step-1);
            int rightWinner = go((start+end)/2+1, end, size/2,step-1);

            if(targetGroup.contains(leftWinner) && targetGroup.contains(rightWinner)){
                answer = Math.min(answer,step);
                return leftWinner;
            }else if(targetGroup.contains(leftWinner)){
                return leftWinner;
            } else if (targetGroup.contains(rightWinner)){
                return rightWinner;
            }else{
                return leftWinner;
            }
        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n = 8;
        int a = 4;
        int b = 7;

        int a2 = 1;
        int b2 =2;

        System.out.println(sol.solution(n,a,b));
        System.out.println(sol.solution(n,a2,b2));
    }
}
