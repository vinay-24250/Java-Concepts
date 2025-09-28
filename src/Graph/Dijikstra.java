package Graph;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class Dijikstra {

    static class Edge{
        int src;
        int dest;
        int weight;

        Edge(int s , int d ,int w){
            this.src = s;
            this.dest = d;
            this.weight =w;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){

        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0 ,1,2));
        graph[0].add(new Edge(0 ,2,4));
        graph[1].add(new Edge(1 ,2,1));
        graph[1].add(new Edge(1 ,3,7));
        graph[2].add(new Edge(2 ,4,3));
        graph[3].add(new Edge(3 ,5,1));
        graph[4].add(new Edge(4 ,3,2));
        graph[4].add(new Edge(4 ,5,5));

    }

    static class Pair implements Comparable<Pair>{
        public Pair(int n, int d) {
            this.node = n;
            this.dist = d;
        }

        int node;
        int dist;


        @Override
        public int compareTo(Pair p2) {
            return this.dist - p2.dist; // set pairs in ascending order
            // descending _ p2.dist - this.dist
        }
    }

    public static void dijisktra(ArrayList<Edge> graph[] ,int src ,int V){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int dist[] = new int[V];
        boolean visited[] = new boolean[V];

        for(int i=0;i<V;i++){
            if(i != src){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        pq.add(new Pair(0 ,0));

        while(!pq.isEmpty()){
            Pair current = pq.remove();

            if(!visited[current.node]){
                visited[current.node] = true;

                for(int i=0;i<graph[current.node].size();i++){
                    Edge e = graph[current.node].get(i);

                    int u = e.src;
                    int v = e.dest;
                    if(dist[u] + e.weight < dist[v]){
                        dist[v] = dist[u] + e.weight;
                        pq.add(new Pair(v ,dist[v]));
                    }
                }

            }
        }
        
        for(int i=0;i<V;i++){
            System.out.print(dist[i] + " ");
        }
    }



    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> graph[] =new ArrayList[V];
        createGraph(graph);
        dijisktra(graph , 0 ,V);
    }
}
