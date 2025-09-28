package Tree;

import javax.swing.tree.TreeNode;
import java.util.LinkedList;
import java.util.Queue;

public class GenerateTree {

    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int i = -1;
        public  static Node buildTree(int nodes[]){
            i++;
            if(nodes[i] == -1) return null;

            Node newNode = new Node(nodes[i]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }
    }

    public static void preOrder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void inOrder(Node root){
        if(root == null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static void postOrder(Node root){
        if(root == null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    //Level Order (BFS)
    public static void levelOrder(Node root){
        if(root == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currentNode = q.remove();

            if(currentNode == null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else {
                System.out.print(currentNode.data);
                if (currentNode.left != null) {
                    q.add(currentNode.left);
                }
                if (currentNode.right != null) {
                    q.add(currentNode.right);
                }
            }
        }
    }

    public static void kthLevelSum(Node root , int k){
        if(root == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int level =0;

        while(!q.isEmpty()){

            int size = q.size();
            int sum = 0;

            for(int i=0;i<size;i++){
                Node node = q.poll();
                if(level == k){
                    sum +=node.data;
                }
                if(node.left != null) {q.add(node.left);}
                if(node.right != null){q.add(node.right);}
            }
        }
    }

    public static int countNodes(Node root){

        if(root == null){
            return 0;
        }
        int leftNodes = countNodes(root.left);
        int rightNodes = countNodes(root.right);

        return rightNodes + leftNodes +1;
    }

    public static int sumofNodes(Node root){

        if(root == null){
            return 0;
        }
        int leftSum = sumofNodes(root.left);
        int rightSum = sumofNodes(root.right);

        return leftSum + rightSum + root.data;

    }

    public static int height(Node root){
        if(root == null){
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight , rightHeight) +1;
    }

    public static int treeDiameter(Node root){       //Time complexity - O(N^2)

        if(root == null) return 0;

        int dia1 = treeDiameter(root.left);
        int dia2 = treeDiameter(root.right);
        int dia3 = height(root.left) + height(root.right) +1;

        return Math.max(Math.max(dia1 , dia2) , dia3);
    }

    static class HeightDia{
        int height;
        int dia;

        HeightDia(int height , int dia){
            this.height = height;
            this.dia = dia;
        }
    }
public static HeightDia treeDia(Node root){

        if(root == null){
            new HeightDia(0 ,0);
        }

        HeightDia left = treeDia(root.left);
        HeightDia right = treeDia(root.right);

        int myHeight = Math.max(left.height , right.height) + 1;
        int dia1 = left.dia;
        int dia2 = right.dia;
        int dia3 = left.height + right.height + 1;

        int myDia = Math.max(Math.max(dia1 , dia2) , dia3);

        HeightDia myData = new HeightDia(myHeight , myDia);
        return myData;
}
    public static void main(String[] args) {
       int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
       BinaryTree tree = new BinaryTree();
       Node root = tree.buildTree(nodes);
       int count = countNodes(root);
       System.out.println(count);

       int sum = sumofNodes(root);
       System.out.println(sum);

       int height = height(root);
       System.out.println(height);

       System.out.print(treeDia(root));
    }
}
