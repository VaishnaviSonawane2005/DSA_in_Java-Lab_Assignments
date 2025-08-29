//Name: Sonawane Vaishnavi Deepak
//Class: SY-B (S3)
//Roll.No: 127
//Assignment: Implementation of Kruskal's Algorithm to find MST

import java.util.Scanner;
public class Kruskal_Algorithm{
    static int INF=99;
    static  int n=5;
    static int  parent[]=new int[n];
    static int find(int i ){
        while(parent[i]!=i){
            i=parent[i];
        }
        return i;
    }
    static void union (int i,int j)
    {
        int a=find(i);
        int b=find(j);
        parent[a]=b;
    }
    static void MST(int cost[][]) {
        int mincost=0;
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        int Edgecount=1;

        while(Edgecount<n) {
            int min=INF,x=0,y=0;
            for (int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    if(find(i)!=find(j)&&min>cost[i][j]) {
                        min = cost[i][j];
                        x = i;
                        y = j;
                    }
                }
            }
            union(x,y);
            mincost=mincost+cost[x][y];
            System.out.printf("Edge count(%d(%d,%d)) min cost is %d\n", Edgecount++, x,y,min);
        }
        System.out.println("Cost of MST is:"+mincost);
    }
    public static void main(String[] args) {
        Scanner S=new Scanner (System.in);

        System.out.println("Enter the total number of Edges: ");
        int n=S.nextInt();
        int [][] cost=new int[n][n];
        System.out.println("Enter the value of Matrix(INF = 99):");
        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                cost[i][j]=S.nextInt();
            }
        }
        MST(cost);
    }
}