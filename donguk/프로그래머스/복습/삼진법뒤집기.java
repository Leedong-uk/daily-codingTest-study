package donguk.프로그래머스.복습;

public class 삼진법뒤집기 {
    static class Solution{
        public int solution (int n){
            int answer = 0;
            int mock = n;
            int division = 0;
            StringBuilder sb = new StringBuilder();

            while(mock>0){
                division = mock%3;
                mock /= 3;
                sb.append(String.valueOf(division));
            }
            int length = sb.length()-1;
            for(int i = 0 ; i<sb.length();i++){
                answer += (Math.pow(3,(length-i))) * (sb.charAt(i) -'0');
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 45;
        int n2 = 125;

        System.out.println(sol.solution(n1));
        System.out.println(sol.solution(n2));
    }
}
