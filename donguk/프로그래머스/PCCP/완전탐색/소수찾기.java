package donguk.프로그래머스.PCCP.완전탐색;

public class 소수찾기 {
    static class Solution{
        static int answer;
        static boolean[] isAnswer;
        static boolean[] isNotPrime;
        public int solution(String numbers){
            answer = 0;
            int n = 10000000;
            isNotPrime = new boolean[n];
            isAnswer = new boolean[n];

            isNotPrime[0] = true;
            isNotPrime[1] = true;

            for(int i = 2 ; i< (int)(Math.sqrt(n))+1; i++){
                for(int j = i*i; j< n; j = j+i){
                    isNotPrime[j] = true;
                }
            }

            Character[] number = new Character[numbers.length()];
            for(int i = 0 ; i<numbers.length();i++){
                char ch = numbers.charAt(i);
                number[i] = ch;
            }

            for(int i=1; i<numbers.length()+1;i++){
                Character[] tmp = new Character[numbers.length()];
                boolean[] visited = new boolean[numbers.length()];
                comb(number,tmp,visited,0,i);
            }

            return answer;
        }

        public void comb(Character[]number, Character[] tmp,boolean[] visited ,int cnt,int target){
            if(cnt == target){
                StringBuilder sb = new StringBuilder();
                for(int i = 0; i < target; i++){
                    sb.append(tmp[i]);
                }
                int newNumber = Integer.parseInt(sb.toString());

                if(!isAnswer[newNumber] && !isNotPrime[newNumber]){
                    isAnswer[newNumber] = true;
                    answer++;
                    return;
                }
                return;

            }

            for(int i = 0; i<number.length;i++){
                if(visited[i])
                    continue;
                visited[i] = true;
                tmp[cnt] = number[i];
                comb(number,tmp,visited,cnt+1,target);
                visited[i] = false;
            }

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
