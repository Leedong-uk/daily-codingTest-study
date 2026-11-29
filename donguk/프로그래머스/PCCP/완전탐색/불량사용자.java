package donguk.프로그래머스.PCCP.완전탐색;

import java.util.HashSet;
import java.util.Set;

public class 불량사용자 {
    static class Solution{
        String[] userId;
        String[] bannedId;
        HashSet<Set<Integer>> answerSet;

        public int solution(String[] user_id,String[] banned_id){
            userId = user_id;
            bannedId= banned_id;
            answerSet = new HashSet<>();

            start(0,new HashSet<>(),new boolean[userId.length]);

            return answerSet.size();
        }

        private void start(int cnt,Set<Integer> tmp,boolean[] visited){
            if(bannedId.length == cnt){
                answerSet.add(new HashSet<>(tmp));
                return;
            }

            for(int i=0; i<userId.length; i++){
                if(bannedId[cnt].length() != userId[i].length())
                    continue;

                if(visited[i])
                    continue;


                boolean flag = false;

                for(int j = 0 ; j<bannedId[cnt].length();j++){
                    if(bannedId[cnt].charAt(j) == '*')
                        continue;

                    if (bannedId[cnt].charAt(j) != userId[i].charAt(j)) {
                        flag = true;
                        break;
                    }
                }

                if(!flag){
                    visited[i] = true;
                    tmp.add(i);

                    start(cnt+1,tmp,visited);

                    visited[i] = false;
                    tmp.remove(i);
                }
            }

        }
    }


    public static void main(String[] args) {
        Solution sol = new Solution();

        String[] userId1 = {"frodo", "fradi", "crodo", "abc123", "frodoc"};
        String[] bannedId1 = {"fr*d*", "abc1**"};

        String[] userId2 = {"frodo", "fradi", "crodo", "abc123", "frodoc"};
        String[] bannedId2 = {"*rodo", "*rodo", "******"};

        String[] userId3 = {"frodo", "fradi", "crodo", "abc123", "frodoc"};
        String[] bannedId3 = {"fr*d*", "*rodo", "******", "******"};

        System.out.println(sol.solution(userId1, bannedId1));
        System.out.println(sol.solution(userId2, bannedId2));
        System.out.println(sol.solution(userId3, bannedId3));
    }

}
