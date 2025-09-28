package BST;

import java.util.ArrayList;

public class BSTSearch {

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

    public static Node insert(Node root , int val){       //O(h)
        if(root == null){
            root = new Node(val);
            return root;
        }
        if(root.data > val){
            root.left = insert(root.left , val);
        }else{
            root.right = insert(root.right , val);
        }
        return root;
    }

    public static void inOrder(Node root){
        if(root == null) return;

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static boolean search(Node root , int key){

        if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }else if(root.data > key){
             return search(root.left , key);
        }else{
            return search(root.right , key);
        }
    }

    public static Node delete(Node root , int delVal){
        if(root.data > delVal){
            root.left = delete(root , delVal);
        }else if(root.data < delVal){
            root.right = delete(root , delVal);
        }else{
            //Case 1
            if(root.left == null && root.right == null){
                return null;
            }
            //Case 2
             if(root.left == null){
                 return root.right;
            }else if(root.right == null){
                 return root.left;
             }
             // Case 3
            Node IS = inOrderSuccesssor(root.right);
             root.data = IS.data;
             root.right = delete(root.right , IS.data);
        }
        return root;
    }

    public static Node inOrderSuccesssor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }

    public static void printInRange(Node root , int X , int Y){

        if(root == null){
            return;
        }

        if(root.data >= X && root.data <= Y){
            printInRange(root.left , X ,Y);
            System.out.print(root.data + " ");
            printInRange(root.right , X ,Y);
        }else if(root.data <= X){
            printInRange(root.right , X ,Y);
        }else{
            printInRange(root.left , X ,Y);
        }
    }

    public static void pathtoLeaf(Node root , ArrayList<Integer> path){
        if(root == null){
            return;
        }
        path.add(root.data);
        if(root.left == null && root.right == null){
            printPath(path);
        }else{
            pathtoLeaf(root.left , path);
            pathtoLeaf(root.right , path);
        }
        path.remove(path.size() - 1);
    }

    private static void printPath(ArrayList<Integer> path) {

        for(int val : path){
            System.out.print(val + " -> " );
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int values[] = {3, 2, 5, 1, 4, 6};
        Node root = null;

        for(int i=0;i<values.length ;i++){
            root = insert(root , values[i]);
        }
//          inOrder(root);
//        boolean res = search(root , 3);
//        System.out.print(res);
//
//        delete(root , 5);
//
//        inOrder(root);
//        System.out.println();
//        printInRange(root , 3 ,6);
//        System.out.println();
        pathtoLeaf(root ,new ArrayList<>());
    }

}
