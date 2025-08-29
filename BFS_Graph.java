//Name: Sonawane Vaishnavi Deepak
//Class: SY-B (S3)
//Roll.No: 127
//Assignment: Implementation of Breadth First Traversal (BFS) of a Graph

import java.util.*;

//@SuppressWarnings(una)
public class BFS_Graph {
    int V;
    LinkedList<Integer>[] adj;
    Queue<Integer> q;

    // Constructor to initialize the graph
    BFS_Graph(int V){
        this.V = V;
        adj = new LinkedList[V];
        for (int i = 0; i < V; i++) {
            adj[i] = new LinkedList<>();
        }
        q = new LinkedList<>();
    }

    // Method to add an edge to the graph
    public void edge(int V, int W){
        adj[V].add(W);
    }

    // Method to perform BFS traversal from a given node
    public void BFS(int a){
        int x;
        boolean[] nodes = new boolean[V]; // Fixed to use V
        nodes[a] = true;
        q.add(a);

        while(q.size() != 0) {
            a = q.poll();
            System.out.print(a + " ");

            // Traverse all adjacent nodes of the current node
            for (int i = 0; i < adj[a].size(); i++) {
                x = adj[a].get(i);

                if (!nodes[x]) {
                    nodes[x] = true;
                    q.add(x);
                }
            }
        }
    }

    public static void main(String[] args) {
        BFS_Graph sc = new BFS_Graph(5);
        sc.edge(0, 1);
        sc.edge(0, 2);
        sc.edge(0, 4);
        sc.edge(2, 4);
        sc.edge(2, 3);
        sc.edge(3, 4);
        sc.BFS(0);
    }
}
