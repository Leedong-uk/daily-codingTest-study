package donguk.프로그래머스.PCCP.완전탐색;

import java.util.Arrays;
import java.util.ArrayList;

public class 모의고사 {
    static class Solution {
        public int[] solution(int[] answers) {
            int[][] people = {
                    {1, 2, 3, 4, 5},
                    {2, 1, 2, 3, 2, 4, 2, 5},
                    {3, 3, 1, 1, 2, 2, 4, 4, 5, 5}
            };

            int[] score = new int[3];

            // 점수 계산
            for (int j = 0; j < people.length; j++) {
                int[] p = people[j];

                for (int i = 0; i < answers.length; i++) {
                    if (p[i % p.length] == answers[i]) {
                        score[j]++;
                    }
                }
            }

            // 최고 점수 찾기
            int max = 0;
            for (int i = 0; i < score.length; i++) {
                max = Math.max(max, score[i]);
            }

            // 최고 점수를 받은 사람 찾기
            ArrayList<Integer> list = new ArrayList<>();

            for (int i = 0; i < score.length; i++) {
                if (score[i] == max) {
                    list.add(i + 1);
                }
            }

            // 배열 변환
            int[] answer = new int[list.size()];

            for (int i = 0; i < list.size(); i++) {
                answer[i] = list.get(i);
            }

            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] answer1 = {1, 2, 3, 4, 5};
        int[] answer2 = {1, 3, 2, 4, 2};

        System.out.println(Arrays.toString(sol.solution(answer1)));
        System.out.println(Arrays.toString(sol.solution(answer2)));
    }
}