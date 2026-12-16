package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.Arrays;

public class 줄서는방법 {
    static ArrayList<Integer> numbers;
    static class Solution{
        public int[] solution(int n, long k){
            int[] answer = {};
            ArrayList<Integer> result = new ArrayList<>();
            numbers = new ArrayList<>();

            for(int i=0; i<n; i++){
                numbers.add(i+1);
            }
            k--;

            for(int i = 0; i<n ; i++){
                long groupSize = factorial(n-1-i);
                int numberIdx = (int) (k/groupSize);
                result.add(numbers.get(numberIdx));
                numbers.remove(numberIdx);
                if(numbers.isEmpty())
                    break;
                k = k%groupSize;

            }
            answer = result.stream()
                    .mapToInt(x->x)
                    .toArray();

            return answer;
        }

        private long factorial(int n){
            if(n <= 1)
                return 1;

            return n* factorial(n-1);
        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n = 3;
        long k = 5;

        System.out.println(Arrays.toString(sol.solution(n,k)));
    }
}
