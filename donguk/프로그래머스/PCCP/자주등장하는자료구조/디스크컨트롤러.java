package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.Arrays;
import java.util.PriorityQueue;

public class 디스크컨트롤러 {
    static class Solution {
        public int solution(int[][] jobs) {
            int answer = 0;
            int time = 0;
            int idx = 0;

            // 우선순위: 작업 소요 시간이 짧은 것 -> 요청 시각이 빠른 것 -> 작업 번호가 작은 것
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
                if (a[1] == b[1]) {
                    if (a[0] == b[0])
                        return a[2] - b[2];
                    else
                        return a[0] - b[0];
                } else {
                    return a[1] - b[1];
                }
            });

            Arrays.sort(jobs, (a, b) -> a[0] - b[0]);

            while (idx < jobs.length || !pq.isEmpty()) {

                while (idx < jobs.length && jobs[idx][0] <= time) {
                    int[] tmp = {jobs[idx][0], jobs[idx][1], idx};
                    pq.add(tmp);
                    idx++;
                }

                if (pq.isEmpty()) {
                    time = jobs[idx][0];
                } else {
                    int[] job = pq.poll();

                    time += job[1];
                    answer += time - job[0];
                }
            }

            return answer / jobs.length;
        }
    }
}
