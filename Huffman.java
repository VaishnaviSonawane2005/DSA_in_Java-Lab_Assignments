//Name: Sonawane Vaishnavi Deepak
//Class: SY-B (S3)
//Roll.No: 127
//Assignment: Implementation of Huffman Tree

import java.util.Scanner;
import java.util.PriorityQueue;
import java .util.Comparator;


class hNode{
    int data;
    char c;
    hNode left;
    hNode right;
}

class MComp implements Comparator<hNode>{
    public int compare(hNode x, hNode y){
        return x.data - y.data;
    }
}


public class Huffman {


    public static void printCode(hNode root, String s) {
        if(root.left == null && root.right == null && Character.isLetter(root.c)) {
            System.out.println(root.c + ":" + s);
            return;
        }
        printCode(root.left, s + "0");
        printCode(root.right, s + "1");
    }
    public static void main(String[] args){

     /*   System.out.println("Enter the 6 data :");
        for(int i=0;i<=6;i++){
            int a= s.nextInt();
        }

        System.out.println("Enter the frequency :");
        for(int i=0; i<=6;i++){
            char b= new nextChar;
       }
        */

        int n = 7;
        char[] charArray = {'a', 'b', 'c', 'd', 'e', 'f', 'g'};
        int[] charfreq = {2, 5, 8, 6, 7, 9, 1};
        PriorityQueue<hNode> q = new PriorityQueue<>(n, new MComp());

        for (int i = 0; i < n; i++) {
            hNode hn = new hNode();

            hn.c = charArray[i];
            hn.data = charfreq[i];

            hn.left = null;
            hn.right = null;
            q.add(hn);
        }
        hNode root = null;
        while (q.size() > 1) {

            hNode x = q.peek();
            q.poll();

            hNode y = q.peek();
            q.poll();

            hNode p = new hNode();  // Here p is parent node of x and y
            p.data = x.data + y.data;
            p.c = '-';

            p.left = x;
            p.right = y;

            root = p;
            q.add(p);
        }
        printCode(root, " ");
    }
}