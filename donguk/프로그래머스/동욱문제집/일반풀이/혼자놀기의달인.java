package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;

public class 혼자놀기의달인 {
    static class Solution{
        public int solution (int[] cards){
            ArrayList<Integer> groupSize = new ArrayList<>();
            HashSet<Integer> visited = new HashSet<>();

            for(int i = 0 ; i<cards.length; i++){
                if(visited.contains(i))
                    continue;

                ArrayDeque<Integer> q = new ArrayDeque<>();
                int cnt = 1;

                visited.add(i);
                q.add(i);

                while(!q.isEmpty()){
                    int currentBoxIndex = q.poll();
                    int currentCard = cards[currentBoxIndex];

                    int nextBoxIndex = currentCard-1;

                    if(visited.contains(nextBoxIndex))
                        break;

                    cnt++;
                    visited.add(nextBoxIndex);
                    q.add(nextBoxIndex);
                }

                if(cnt == cards.length)
                    return 0;
                else
                    groupSize.add(cnt);
            }


            groupSize.sort((a,b) -> b-a);
            return groupSize.get(0) * groupSize.get(1);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] cards = {8,6,3,7,2,5,1,4};

        System.out.println(sol.solution(cards));
    }
}
