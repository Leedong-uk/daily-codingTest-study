package donguk.프로그래머스.복습;

public class 이상한문자만들기 {
    static class Solution{
        public String solution (String s){
            String answer = "";
            s= s.toLowerCase();
            StringBuilder sb = new StringBuilder();
//          a -> 95 , A -> 65

            int idx = 0;
            for(int i=0; i<s.length(); i++){
                char ch = s.charAt(i);
                if(ch == ' '){
                    idx = 0;
                    sb.append(ch);
                }else{
                    if(idx%2 ==0){
                        char newCh = (char)((ch-'a')+'A');
                        sb.append(newCh);
                        idx++;
                    }else{
                        sb.append(ch);
                        idx++;
                    }

                }
            }
            answer = sb.toString();
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String s = "try hello world";

        System.out.println(sol.solution(s));
    }
}
