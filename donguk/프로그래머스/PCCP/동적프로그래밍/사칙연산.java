package donguk.프로그래머스.PCCP.동적프로그래밍;

public class 사칙연산 {
    static class Solution{
        public int solution(String arr[]){
            int answer = -1;
            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        String[] arr1 = {"1", "-", "3", "+", "5", "-", "8"};
        String[] arr2 = {"5", "-", "3", "+", "1", "+", "2", "-", "4"};

        System.out.println(sol.solution(arr1));
        System.out.println(sol.solution(arr2));

    }


}
