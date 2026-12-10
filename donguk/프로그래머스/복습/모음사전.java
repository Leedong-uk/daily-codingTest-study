package donguk.프로그래머스.복습;

public class 모음사전 {
    static class Solution{
        static Character[] words;
        static int answer;
        static int cnt;
        public int solution(String word){
            answer = 0;
            cnt = 0;
            words = new Character[]{'A','E','I','O','U'};
            dfs(new StringBuilder(),word);
            return answer;
        }

        private void dfs(StringBuilder record, String target){
            if(record.toString().equals(target)){
                answer = cnt;
                return;
            }

            if(record.length() == 5)
                return;


            for(int i=0; i<5;i++){
                StringBuilder newRecord = new StringBuilder(record);
                newRecord.append(words[i]);
                cnt++;
                dfs(newRecord, target);

                if(answer!=0)
                    break;
            }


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
