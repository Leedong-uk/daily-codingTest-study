package donguk.프로그래머스.PCCP.해시;

import java.util.HashSet;

public class 전화번호목록 {
    static class Solution{
        public boolean solution (String[] phone_book){
            boolean answer = true;
            HashSet<String> phoneSet = new HashSet<>();

//            O(N) => 10^6
            for (String p : phone_book)
                phoneSet.add(p);

//            O(N*M) => 10^6*20 = 10^7
            for(String p : phone_book){
                phoneSet.remove(p);
                StringBuilder sb = new StringBuilder();

                for(int i = 0; i<p.length();i++){
                    sb.append(p.charAt(i));
                    if(phoneSet.contains(sb.toString()))
                        return false;
                }
                phoneSet.add(p);
            }
            return answer;
        }
    }

    public static void main (String[] args) {
        Solution sol = new Solution();

        String[] phone_book1 = {"119", "97674223", "1195524421"};
        String[] phone_book2 = {"123","456","789"};
        String[] phone_book3 = {"12","123","1235","567","88"};


        System.out.println(sol.solution(phone_book1));
        System.out.println(sol.solution(phone_book2));
        System.out.println(sol.solution(phone_book3));


    }
}
