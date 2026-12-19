package algorithms.graphs;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Queue;

public class BreadthFirstDepthFirstTraversal {
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
        // Har vertex ke liye ek empty adjacency list banao.
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,2));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,3));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,2));


    }
    static void bfs(ArrayList<Edge>[] graph, int start) {
       Queue<Integer> queue = new ArrayDeque<>();
       boolean visited[] = new boolean[graph.length];
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty())
        {
            int current = queue.remove();
            System.out.println(current);
            for (Edge edge : graph[current])
            {
                if(!visited[edge.dest]){
                    visited[edge.dest] = true;
                    queue.add(edge.dest);
                }
            }
        }
    }
    static void dfs(int current, boolean[] visited, ArrayList<Edge>[] graph) {
        System.out.println(current);
        visited[current] = true;

        for (Edge edge : graph[current]) {
            if (!visited[edge.dest]) {
                dfs(edge.dest, visited, graph);
            }
        }
    }
    public static void main(String[] args) {
        int vertices = 4;
        ArrayList<Edge>[] graph = new ArrayList[vertices];

        createGraph(graph);

        for (int vertex = 0; vertex < graph.length; vertex++) {
            System.out.print(vertex + " -> ");

            for (Edge edge : graph[vertex]) {
                System.out.print(edge.dest + " ");
            }

            System.out.println();
        }

        System.out.print("BFS starting from vertex 0: ");
        bfs(graph, 0);

        System.out.println("DFS starting from vertex 0:");
        boolean[] visited = new boolean[graph.length];
        dfs(0, visited, graph);
    }
}
