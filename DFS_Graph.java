//Name: Sonawane Vaishnavi Deepak
//Class: SY-B (S3)
//Roll.No: 127
//Assignment: Implementation of Depth First Traversal (DFS) of a Graph

import java.util.*;

public class DFS_Graph {
    int V;
    LinkedList<Integer>[] adj;
    Stack<Integer> s;

    // Constructor to initialize the graph
    DFS_Graph(int V){
        this.V = V;
        adj = new LinkedList[V];
        for (int i = 0; i < V; i++) {
            adj[i] = new LinkedList<>();
        }
        s = new Stack<>();
    }

    // Method to add an edge to the graph
    public void edge(int V, int W){
        adj[V].push(W);
    }

    // Method to perform BFS traversal from a given node
    public void DFS(int a){
        int x;
        boolean[] nodes = new boolean[V]; // Fixed to use V
        nodes[a] = true;
        s.push(a);

        while(s.size() != 0) {
            a = s.pop();
            System.out.print(a + " ");

            // Traverse all adjacent nodes of the current node
            for (int i = 0; i < adj[a].size(); i++) {
                x = adj[a].get(i);

                if (!nodes[x]) {
                    nodes[x] = true;
                    s.push(x);
                }
            }
        }
    }

    public static void main(String[] args) {
        DFS_Graph sc = new DFS_Graph(5);
        sc.edge(0, 1);
        sc.edge(0, 2);
        sc.edge(0, 4);
        sc.edge(2, 4);
        sc.edge(2, 3);
        sc.edge(3, 4);
        sc.DFS(0);
    }
}

