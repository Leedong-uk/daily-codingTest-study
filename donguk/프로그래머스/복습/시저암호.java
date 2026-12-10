package donguk.프로그래머스.복습;

public class 시저암호 {
    static class Solution{
        public String solution(String s, int n ){
            String answer = "";
            StringBuilder sb = new StringBuilder();
            for(int i = 0 ; i<s.length(); i++){
                char ch = s.charAt(i);
                if (ch == ' ') {
                    sb.append(ch);
                }else if ('A'<= ch && ch<='Z'){
                    char newCh = (char) (((ch-'A')+n )%26 + 'A');
                    sb.append(newCh);
                }else if('a' <= ch && ch<= 'z'){
                    char newCh = (char)(((ch-'a')+n)%26 + 'a');
                    sb.append(newCh);
                }
            }
            answer = sb.toString();
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String s1 = "AB";
        int n1 = 1;

        String s2 = "z";
        int n2 = 1;

        String s3="a B z";
        int n3 =4;

        System.out.println(sol.solution(s1, n1));
        System.out.println(sol.solution(s2, n2));
        System.out.println(sol.solution(s3, n3));

    }
}
