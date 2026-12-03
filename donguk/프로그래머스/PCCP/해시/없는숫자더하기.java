package donguk.프로그래머스.PCCP.해시;

import java.util.HashSet;

public class 없는숫자더하기 {
    static class Solution{
        public int solution (int[] numbers){
            int answer = -1;
            int tmp = 0;

            HashSet<Integer> numSet = new HashSet<>();
            for(int n : numbers)
                numSet.add(n);

            for(int i = 0; i<10; i++){
                if (numSet.contains(i))
                    continue;
                tmp+=i;
            }

            if(tmp !=0)
                answer = tmp;
            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] numbers1 = {1,2,3,4,6,7,8,0};
        int[] numbers2 = {5,8,4,0,6,7,9};

        System.out.println(sol.solution(numbers1));
        System.out.println(sol.solution(numbers2));

    }

}
