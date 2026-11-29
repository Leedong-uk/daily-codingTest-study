package donguk.프로그래머스.PCCP.완전탐색;

import java.util.ArrayList;
import java.util.HashSet;

public class 수식최대화 {
    static class Solution{
        static ArrayList<int[]> result;
        public long solution(String expression){
            long answer = 0;
            result = new ArrayList<>();
            ArrayList<String> numbers = new ArrayList<>();
            ArrayList<Character> operators = new ArrayList<>();
            HashSet<Character> opSet = new HashSet<>();
            ArrayList<Character> opList = new ArrayList<>();
            StringBuilder sb = new StringBuilder();

//            number 와 operator 분리
            for(int i = 0 ; i<expression.length();i++){
                char ch = expression.charAt(i);

                if(ch == '*' || ch=='+' ||ch=='-'){
                    numbers.add(sb.toString());
                    sb = new StringBuilder();

                    operators.add(ch);
                    opSet.add(ch);

                }else{
                    sb.append(ch);
                }
            }

//            마지막 number 넣기
            if(!sb.isEmpty()){
                numbers.add(sb.toString());
            }

//            현재 나온 operator 종류를 List로 전환
            for(char c : opSet){
                opList.add(c);
            }

//            operList 만큼 모든 index 조합 계산
            generate(0,opList.size(),new int[opList.size()],new boolean[opList.size()]);

//            index 조합 마다 사용할 numList 구하기 (원본 보존을 위한)
            for(int[] r : result){
                ArrayList<Long> numList = new ArrayList<>();

                for(String num : numbers){
                    numList.add(Long.parseLong(num));
                }

//            index 조합 마다 사용할 opList 구하기 (원본 보존을 위한)
                ArrayList<Character> opCopy = new ArrayList<>(operators);

                for(int i = 0; i < r.length; i++){
//                    조합의 우선순위에 맞는 operator 꺼내고
                    Character operator = opList.get(r[i]);

                    for(int j = 0; j < opCopy.size(); j++){
//                        operatorList 돌면서 현재 우선 순위와 같은 operator 구하고
                        if(opCopy.get(j) == operator){
//                            찾았으면 해당 index 와 index+1 값을 numberList에서 가져와 피 연산자 구하고
                            long left = numList.get(j);
                            long right = numList.get(j+1);
                            long value = 0;

//                            연산자에 맞게 value 계산
                            if(operator == '+'){
                                value = left + right;
                            }else if(operator == '-'){
                                value = left - right;
                            }else if(operator == '*'){
                                value = left * right;
                            }

//                            numList에 원래 자리에 계산된 값 넣고
                            numList.set(j, value);
//                            기존에 있었던 숫자 2개 삭제 (operator와 index 맞추기 위함)(인데 위에서 하나 삭제함)
                            numList.remove(j+1);
//                            operator 도 삭제 (numList와 인덱스 맞추기)
                            opCopy.remove(j);
                            j--;
                        }
                    }
                }

                answer = Math.max(answer, Math.abs(numList.get(0)));
            }

            return answer;
        }

        public void generate(int cnt,int total,int[] tmp,boolean[] visited){

            if(cnt == total){
                result.add(tmp.clone());
                return;
            }

            for(int i = 0; i<total ; i++){
                if(visited[i])
                    continue;
                visited[i] = true;
                tmp[cnt] = i;
                generate(cnt+1,total,tmp,visited);
                visited[i] = false;
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String expression1 = "100-200*300-500+20";
        String expression2 = "50*6-3*2";

        System.out.println(sol.solution(expression1));
        System.out.println("ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ");
        System.out.println(sol.solution(expression2));
    }
}
