package donguk.프로그래머스.PCCP.정렬;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class K번째수 {
    static class Solution{
        public int[] solution(int[] array, int[][] commands){
            int[] answer= new int[commands.length];

            for(int i = 0; i<commands.length;i++){
                int start = commands[i][0];
                int end = commands[i][1];
                int k = commands[i][2];

                if (start == end) {
                    answer[i] = array[start-1];

                } else if (start == 1 && end == array.length) {
                    int[] newArray = Arrays.stream(array)
                            .sorted()
                            .toArray();
                    answer[i] = newArray[k - 1];

                }else{
                    ArrayList<Integer> tmp = new ArrayList<>();
                    for(int j = start-1; j<end;j++){
                        tmp.add(array[j]);
                    }
                    Collections.sort(tmp);
                    answer[i] = tmp.get(k-1);
                }
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] array = {1, 5, 2, 6, 3, 7, 4};
        int[][] commands = {{2, 5, 3}, {4, 4, 1}, {1, 7, 3}};

        System.out.println(Arrays.toString(sol.solution(array, commands)));
    }
}
