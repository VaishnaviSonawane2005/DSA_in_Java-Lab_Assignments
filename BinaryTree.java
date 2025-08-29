//Name: Sonawane Vaishnavi Deepak
//Class: SY-B (S3)
//Roll.No: 127
//Assignment: Implementation of Binary Tree

import java.util.Scanner;

class Node{
    int data;
    Node left,right;

    public Node(int d){
        data=d;
        left=right=null;
    }
}

class Tree{
    Node root;

    public void insert(int num)
    {
        Node nn=new Node(num);
        if(root==null)
        {
            root=nn;
        }
        else
        {
            insertAt(root,nn);
        }

    }
    private void insertAt(Node recentNode,Node nn) {
        Scanner read = new Scanner(System.in);
        do {
            System.out.println("Element " + recentNode.data + " is present");
            System.out.println("CHOOSE WHERE TO INSERT CURRENT NODE:\n 1. Left \n 2. Right\n");
            int enter = read.nextInt();
            if (enter == 1) {
                if (recentNode.left == null) {
                    recentNode.left = nn;
                    break;
                }
                recentNode = recentNode.left;
            }
            else if (enter == 2) {
                if (recentNode.right == null) {
                    recentNode.right = nn;
                    break;
                }
                recentNode = recentNode.right;
            } else {
                System.out.println("INVALID CHOICE ENTERED...!");
            }
        }while(true);

    }
    public void display() {
        System.out.println("Inorder Traversal is:" + " ");
        inorder_Traversal(root);
    }

    private void inorder_Traversal(Node recentNode)
    {
        if(recentNode != null) {
            inorder_Traversal(recentNode.left);
            System.out.print(recentNode.data);
            inorder_Traversal(recentNode.right);
        }
    }

    public int Count_Node(Node root)
    {
        if(root==null)
        {
            return 0;
        }
        else {
            int count = 1;
            count += Count_Node(root.left);
            count += Count_Node(root.right);
            return count;
        }
    }


    public void printleaves(Node root) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            System.out.println(root.data);
        }
        if(root.left !=null) {
            printleaves(root.left);
        }
        if(root.right != null){
            printleaves(root.right);
        }
    }

   /* public int Count_Leaves(Node root) {
        if (root == null) {
            return 0;
        }
        int c=0;
        if (root.left == null && root.right == null) {
           c++;
        }
        if(root.left !=null) {
            Count_Leaves(root.left);
        }
        if(root.right != null){
            Count_Leaves(root.right);
        }
        return c;

    }
    */

    public int Count_Leaves(Node root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        return Count_Leaves(root.left) + Count_Leaves(root.right);
    }


    /*public int max_height(Node root){
        if(root==null){
            return 0;
        }
        int max=Math.max(max_height(root.left),max_height(root.right));
        return max+1;
    }
    */

    public int max_height(Node root)
    {
        if(root==null){
            return 0;
        }
        int leftree=max_height(root.left);
        int rightree=max_height(root.right);
        if(leftree>rightree)
        {
            return leftree+1;
        }
        else
        {
            return rightree+1;
        }
    }
}


public class BinaryTree {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        Tree b = new Tree();
        int c, num;

        int choice;

        do {
            System.out.println("Enter your choice:\n1.INSERT\n2.DISPLAY\n3.DISPLAY NO.OF NODES\n4.DISPLAY LEAVES\n5.COUNT OF CHILDREN\n6.MAX HEIGHT");
            choice = read.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter the data:");
                    num = read.nextInt();
                    b.insert(num);
                    break;

                case 2:
                    b.display();
                    break;

                case 3:
                    System.out.print("Nodes are: " + b.Count_Node(b.root));
                    break;

                case 4:
                    System.out.println("Leaves of tress are ");
                    b.printleaves(b.root);
                    break;

                case 5:
                    System.out.println("Number of leaves are: " + b.Count_Leaves(b.root));
                    break;

                case 6:
                    System.out.println("Maximum Height of Tree is:" + b.max_height(b.root));
                    break;
            }
        System.out.println("  DO YOU WANT TO CONTINUE? (YES=1,NO=0)");
            c = read.nextInt();
        }
        while (c != 0) ;

    }
}