package Graph;

import java.util.ArrayList;

public class CycleDetection {
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0, 1));

        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2)); // back edge creating a cycle
    }

    //Cycle detection in directed graph
    public static boolean cycleDetection(ArrayList<Edge>[] graph, boolean[] visited, int current, boolean[] rec) {
        visited[current] = true;
        rec[current] = true;

        for (int i = 0; i < graph[current].size(); i++) {
            Edge e = graph[current].get(i);

            if (rec[e.dest]) { // back edge found → cycle
                return true;
            } else if (!visited[e.dest]) {
                if (cycleDetection(graph, visited, e.dest, rec)) {
                    return true;
                }
            }
        }

        rec[current] = false; // backtracking step
        return false;
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);

        boolean[] visited = new boolean[V];
        boolean[] rec = new boolean[V];
        boolean isCycle = false;

        // Run DFS from every unvisited node
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (cycleDetection(graph, visited, i, rec)) {
                    isCycle = true;
                    break; // found cycle, no need to continue
                }
            }
        }

        System.out.println("Does the graph contain a cycle? " + isCycle);
    }
}
