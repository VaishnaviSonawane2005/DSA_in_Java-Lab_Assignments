import java.util.Arrays;
import java.util.Scanner;

public class Prims {
    static void graph(int[][] cost, int v){
        int mincost=0;
        int edgecount=1;
        boolean[] visited=new boolean[v];
        Arrays.fill(visited,false);
        visited[0]=true;

        while(edgecount<v){
            int INF=99;
            int min=INF;
            int x=0, y=0;
            for (int i = 0; i < v; i++) {
                if(visited[i]){
                    for (int j = 0; j < v; j++) {
                        if(!visited[j] && min>cost[i][j]){
                            min=cost[i][j];
                            x=i;
                            y=j;
                        }
                    }
                }
            }
            visited[y]=true;
            System.out.printf("Edge is (%d,%d) and min cost is %d\n",x,y,cost[x][y]);
            mincost+=cost[x][y];
            edgecount++;
        }
        System.out.println("Minimum cost is:"+mincost);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of vertices:");
        int v=sc.nextInt();
        System.out.println("Enter the adjacency matrix:");
        int[][] cost=new int[v][v];
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                cost[i][j]=sc.nextInt();
            }
        }
        graph(cost, v);
    }
}
