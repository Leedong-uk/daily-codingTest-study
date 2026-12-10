package donguk.프로그래머스.PCCP.이진탐색;

public class 입국심사 {
    static class Solution{
        public long solution(int n , int[] times){
            long answer = 0;
            long start = 0;
            long end = 1000000000000000000L;

            while(start<end){
                long mid = (start+end)/2;

                long value = 0;
                for(int t : times){
                    value += mid/t;
                }

                if(value>= n)
                    end = mid;
                else
                    start = mid+1;

            }
            answer = start;
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n = 6;
        int[] times = {7, 10};

        System.out.println(sol.solution(n, times));
    }
}
