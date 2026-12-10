package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayDeque;

public class 다리를지나는트럭 {
    static class Solution{
        public int solution(int bridge_length, int weight, int[] truck_weights){
            int answer = 0;
            int bridgeLength = bridge_length;
            int[] truckWeights = truck_weights;
            int totalWeight = 0;
            int truckIdx = 0;

            ArrayDeque<Integer> bridge = new ArrayDeque<>();

            for(int i =0; i<bridgeLength; i++){
                bridge.add(0);
            }

            while(truckIdx<truckWeights.length){
                totalWeight -= bridge.poll();

                int truckWeight = truckWeights[truckIdx];

                if(totalWeight+truckWeight<= weight){
                    bridge.add(truckWeight);
                    totalWeight += truckWeight;
                    truckIdx++;
                }else{
                    bridge.add(0);
                }

                answer++;
            }

            while (totalWeight > 0) {
                totalWeight -= bridge.poll();
                answer++;
            }






            return answer;
        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int bridgeLength1 = 2;
        int weight1 = 10;
        int[] truckWeights1 = {7, 4, 5, 6};

        int bridgeLength2 = 100;
        int weight2 = 100;
        int[] truckWeights2 = {10};

        int bridgeLength3 = 100;
        int weight3 = 100;
        int[] truckWeights3 = {10,10,10,10,10,10,10,10,10,10};

        System.out.println(sol.solution(bridgeLength1, weight1, truckWeights1));
        System.out.println(sol.solution(bridgeLength2, weight2, truckWeights2));
        System.out.println(sol.solution(bridgeLength3, weight3, truckWeights3));


    }
}
