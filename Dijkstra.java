//Name: Sonawane Vaishnavi Deepak
//Class: SY-B (S3)
//Roll.No: 127
//Assignment: Implementation of Dijkstra's Algorithm to find shortest path

import java.util.Scanner;

public class Dijkstra {
    static int TotalVertex;
    static int min_distance(int[] distance, boolean[] visited){
        int m=Integer.MAX_VALUE, m_index=-1;
        for (int i = 0; i < TotalVertex; i++) {
            if(visited[i]==false && distance[i]<=m){
                m=distance[i];
                m_index=i;
            }
        }
        return m_index;
    }
    static void PrintSolution(int[] distance, int VN){
        System.out.println("The shortest distance from the source is:");
        for (int i = 0; i < VN; i++) {
            System.out.println("To "+i+" is "+distance[i]);
        }
    }

    public void dijkstra(int[][] graph, int source){
        int[] distance=new int[TotalVertex];
        boolean[] visited=new boolean[TotalVertex];
        for (int i = 0; i < TotalVertex; i++) {
            distance[i]=Integer.MAX_VALUE;
            visited[i]=false;
        }
        distance[source]=0;

        for (int cnt = 0; cnt < TotalVertex-1; cnt++) {
            int ux=min_distance(distance,visited);
            visited[ux]=true;
            for (int vx = 0; vx < TotalVertex; vx++) {
                if(!visited[vx] && graph[ux][vx]!=-1 && distance[ux]!=Integer.MAX_VALUE
                        && distance[ux]+graph[ux][vx]<distance[ vx] ){
                    distance[vx]=distance[ux]+graph[ux][vx];
                }
            }
        }PrintSolution(distance,TotalVertex);
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Vertices:");
        int NV=sc.nextInt();
        TotalVertex=NV;
        int[][] graph=new int[NV][NV];
        System.out.println("Enter the Adjacency Matrix:");
        for (int i = 0; i < NV; i++) {
            for (int j = 0; j < NV; j++) {
                graph[i][j]=sc.nextInt();
            }
        }
        Dijkstra obj=new Dijkstra();
        obj.dijkstra(graph,0);
    }
}
