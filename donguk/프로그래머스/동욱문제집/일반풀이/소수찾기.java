package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;

public class 소수찾기 {
    static class Solution{
        static HashSet<Integer> dic;
        public int solution (String numbers){
            int answer = 0;
            int max = 100000000;
            int tmp = (int)(Math.sqrt(max)) +1;
            dic = new HashSet<>();

            boolean[] isNotPrime = new boolean[max];
            isNotPrime[0] = true;
            isNotPrime[1] = true;

            for(int i=2; i<tmp; i++){
                for(int j = i*i; j<max; j = j+i){
                    isNotPrime[j] = true;
                }
            }

            for(int i = 1 ; i<numbers.length()+1; i++){
                perm2(0,i,numbers,new StringBuilder(),new boolean[numbers.length()]);
            }

            for(int num :dic){
//                System.out.println(num);
                if(!isNotPrime[num])
                    answer ++;
            }

            return answer;
        }

        private void perm2 (int cnt, int r , String numbers, StringBuilder tmp, boolean[] visited){
            if(cnt == r){
                dic.add(Integer.parseInt(tmp.toString()));
                return;
            }
            for(int i = 0 ; i < numbers.length(); i++){
                if(visited[i])
                    continue;

                visited[i] = true;

                char ch = numbers.charAt(i);
                StringBuilder sb = new StringBuilder(tmp);
                sb.append(ch);

                perm2(cnt+1,r,numbers,sb,visited);

                visited[i] = false;
                sb.deleteCharAt(sb.length()-1);

            }
        }


    }

    public class Pratice {
        int[] num;
        Pratice(int[] num){
            this.num = num;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;

            Pratice pratice = (Pratice) o;
            return Objects.deepEquals(num, pratice.num);
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(num);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();
        String numbers1 = "17";
        String numbers2 = "011";

        System.out.println(sol.solution(numbers1));
        System.out.println(sol.solution(numbers2));
    }
}
