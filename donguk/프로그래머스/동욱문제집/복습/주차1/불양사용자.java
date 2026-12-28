package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.HashSet;

public class 불양사용자 {
    static class Solution{
        HashSet<ArrayList<String>> dic;
        String[] userId;
        String[] bannedId;
        public int solution(String[] userIds, String[] bannedIds){

            dic = new HashSet<>();
            userId = userIds;
            bannedId = bannedIds;

            perm(0, bannedId.length,new boolean[userId.length], new ArrayList<>());

            return dic.size();
        }

        public void perm(int cnt , int n ,boolean[] visited, ArrayList<String> tmp){
            if(cnt== n){
                ArrayList<String> clone = new ArrayList<>(tmp);
                clone.sort((a,b)->a.compareTo(b));
                dic.add(clone);
                return;
            }

            String ban = bannedId[cnt];

            for(int i=0; i< userId.length;i++){
                if(visited[i])
                    continue;

                String user = userId[i];

                if(user.length() != ban.length())
                    continue;

                boolean flag = true;
                for(int j = 0 ; j<user.length(); j++){
                    char userChar = user.charAt(j);
                    char banChar = ban.charAt(j);

                    if(banChar == '*')
                        continue;

                    if(userChar != banChar){
                        flag = false;
                        break;
                    }
                }

                if(flag){
                    tmp.add(user);
                    visited[i] = true;

                    perm(cnt + 1, n,visited, tmp);

                    tmp.remove(tmp.size() - 1);
                    visited[i] = false;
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
