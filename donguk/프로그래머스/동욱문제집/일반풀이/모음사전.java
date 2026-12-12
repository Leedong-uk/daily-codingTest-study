package donguk.프로그래머스.동욱문제집.일반풀이;

public class 모음사전 {
    static class Solution{
        static int step;
        static int answer;
        static Character[] words;
        public int solution(String word){
            answer = 0 ;
            step = 0;
            words = new Character[] {'A','E','I','O','U'};
            go(word,new StringBuilder());
            return answer;
        }

        private boolean go (String target, StringBuilder sb){
            if(target.equals(sb.toString())){
                answer = step;
                return true;
            }

            if(sb.length() == 5)
                return false;

            for(int i = 0; i<5; i++){
                step++;
                sb.append(words[i]);
                if(go(target,sb))
                    return true;
                sb.deleteCharAt(sb.length()-1);
            }
            return false;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String word1 = "AAAAE";
        String word2 = "AAAE";
        String word3 = "I";
        String word4 = "EIO";

        System.out.println(sol.solution(word1));
        System.out.println(sol.solution(word2));
        System.out.println(sol.solution(word3));
        System.out.println(sol.solution(word4));
    }
}
