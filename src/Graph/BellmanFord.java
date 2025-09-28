package Graph;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.PriorityQueue;

public class BellmanFord {

    static class Edge{
        int src;
        int dest;
        int weight;

        Edge(int s ,int d ,int w){
            this.src = s;
            this.dest = d;
            this.weight =w;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){

        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

//        graph[0].add(new Edge(0 ,1,2));
//        graph[0].add(new Edge(0 ,2,4));
//        graph[1].add(new Edge(1 ,2,-4));
//        graph[2].add(new Edge(2 ,3,2));
//        graph[3].add(new Edge(3 ,4,4));
//        graph[4].add(new Edge(4 ,1,-1));

        // Graph with negative cycle: 1 -> 2 -> 3 -> 1
        graph[0].add(new Edge(0, 1, 10));   // 0 → 1
        graph[0].add(new Edge(0, 2, 15));// 0 → 1
        graph[0].add(new Edge(0, 3, 30));// 0 → 1
        graph[1].add(new Edge(1, 3, 40));  // 1 → 2
        graph[1].add(new Edge(1, 0, 10));// 1 → 2
        graph[2].add(new Edge(2, 0, 15));// 2 → 3
        graph[2].add(new Edge(2, 3, 50));// 2 → 3
        graph[3].add(new Edge(3, 0, 30));  // 3 → 1
        graph[3].add(new Edge(3, 1, 40));  // 3 → 1
        graph[3].add(new Edge(3, 2, 50));  // 3 → 1
    }

public static void bellman(ArrayList<Edge> graph[] ,int src ,int V){
        int[] dist = new int[V];
        for(int i=0;i<V;i++){
            if(i != src){
                dist[i] = Integer.MAX_VALUE;
            }
            dist[src] = 0;
        }
        for(int k=0;k<V-1;k++){
            for(int i=0;i<V;i++){
                for(int j=0;j<graph[i].size();j++){
                    Edge e = graph[i].get(j);
                     int u=e.src;
                     int v=e.dest;
                    if(dist[u] != Integer.MAX_VALUE && dist[u] + e.weight < dist[v]){
                        dist[v] = dist[u] + e.weight;
                    }
                }
            }
        }

        for(int i=0;i<V;i++){
            for(int j=0;j<graph[i].size();j++){
                Edge e= graph[i].get(j);

                int u=e.src;
                int v = e.dest;

                if( dist[u] != Integer.MAX_VALUE && dist[u] + e.weight < dist[v]){
                   System.out.print("Graph contains a negative edge cycle");
                   return;
                }
            }
        }
        for(int i=0;i<dist.length;i++){
            System.out.print(dist[i] + " ");
        }
}

public static class Pair implements Comparable<Pair>{
        int node;
        int dist;

        Pair(int n , int d){
            this.node = n;
            this.dist =d;
        }


    @Override
    public int compareTo(Pair p) {
        return this.dist - p.dist;
    }
}

   public static void MST(ArrayList<Edge> graph[] , int V){

       PriorityQueue<Pair> pq = new PriorityQueue<>();
       boolean visited[] = new boolean[V];

       pq.add(new Pair(0,0));
       int mstCost =0;
       while(!pq.isEmpty()){
           Pair curr = pq.remove();
           if(!visited[curr.node]) {
               visited[curr.node] = true;
               mstCost += curr.dist;

               for(int i=0;i<graph[curr.node].size();i++) {
                   Edge e = graph[curr.node].get(i);

                   if(!visited[e.dest]){
                       pq.add(new Pair(e.dest , e.weight ));
                   }
               }
           }
       }
       System.out.print(mstCost);
   }

    public static void main(String[] args) {
      int V = 5;
      ArrayList<Edge> graph[] = new ArrayList[V];
      createGraph(graph);
      // bellman(graph , 0 , V);
        MST(graph ,V);
    }
}
