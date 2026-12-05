package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayList;
import java.util.Arrays;

public class 길찾기게임 {
    static class Solution{
        public int[][] solution ( int [][] nodeInfo){
            int[][] answer = new int[2][nodeInfo.length];
            ArrayList<Node> nodes = new ArrayList<>();
            ArrayList<Integer> tmpAnswer;

            for(int i = 0 ; i<nodeInfo.length; i++){
                int[] tmp = nodeInfo[i];
                Node node = new Node(i+1,tmp[0],tmp[1]);
                nodes.add(node);
            }

            nodes.sort((a,b)->b.y-a.y);

            makeTree(nodes);

            Node root = nodes.get(0);
            tmpAnswer= new ArrayList<>();
            answer[0]= preOrder(root, tmpAnswer)
                    .stream()
                    .mapToInt(x->x)
                    .toArray();

            tmpAnswer= new ArrayList<>();
            answer[1]= postOrder(root,tmpAnswer)
                    .stream()
                    .mapToInt(x->x)
                    .toArray();


            return answer;
        }
        private ArrayList<Integer> preOrder(Node node, ArrayList<Integer> result){

            if(node == null)
                return result;

            result.add(node.number);

            preOrder(node.left,result);
            preOrder(node.right,result);

            return result;
        }

        private ArrayList<Integer> postOrder(Node node, ArrayList<Integer> result){

            if(node == null)
                return result;

            postOrder(node.left,result);
            postOrder(node.right,result);
            result.add(node.number);

            return result;
        }


        private Node makeTree(ArrayList<Node> nodes){
            if(nodes.isEmpty())
                return null;


            Node parent = nodes.get(0);

            ArrayList<Node> leftNodes = new ArrayList<>();
            ArrayList<Node> rightNodes = new ArrayList<>();

            for(int i = 1 ; i<nodes.size();i++){
                if(parent.x> nodes.get(i).x)
                    leftNodes.add(nodes.get(i));
                else
                    rightNodes.add(nodes.get(i));
            }

            parent.left = makeTree(leftNodes);
            parent.right = makeTree(rightNodes);

            return parent;

        }

    }

    static class Node{
        int number;
        int x;
        int y;
        Node right;
        Node left;

        Node(int number , int x , int y ){
            this.number =number;
            this.x = x;
            this.y = y;

        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] nodeInfo = {{5,3},{11,5},{13,3},
                            {3,5},{6,1},{1,3},
                            {8,6},{7,2},{2,2}};

        System.out.println(Arrays.deepToString(sol.solution(nodeInfo)));

    }


}
