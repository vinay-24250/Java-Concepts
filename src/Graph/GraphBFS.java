package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GraphBFS {

    static class Edge{
        int src;
        int dest;

        Edge(int s , int d){
            this.src =s;
            this.dest = d;
        }
    }
   public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }

            graph[0].add(new Edge(0, 1));
            graph[0].add(new Edge(0, 2));

            graph[1].add(new Edge(1, 0));
            graph[1].add(new Edge(1, 3));

            graph[2].add(new Edge(2, 0));
            graph[2].add(new Edge(2, 4));

            graph[3].add(new Edge(3, 1));
            graph[3].add(new Edge(3, 4));
            graph[3].add(new Edge(3, 5));

            graph[4].add(new Edge(4, 2));
            graph[4].add(new Edge(4, 3));
            graph[4].add(new Edge(4, 5));

            graph[5].add(new Edge(5, 3));
            graph[5].add(new Edge(5, 4));
            graph[5].add(new Edge(5, 6));

            graph[6].add(new Edge(6, 5));

//       graph[0].add(new Edge(0,1));
//       graph[1].add(new Edge(1,0));
//
//       graph[1].add(new Edge(1,2));
//       graph[2].add(new Edge(2,1));
//
//       graph[2].add(new Edge(2,3));
//       graph[3].add(new Edge(3,2));
//
//       graph[3].add(new Edge(3,4));
//       graph[4].add(new Edge(4,3));

   }


   // BFS   -----    O(V+E)
        public static void bfs(ArrayList<Edge>[] graph, int V , boolean[] visited, int start){

            Queue<Integer> q = new LinkedList<>();
            q.add(start);

            while(!q.isEmpty()){
                int curr = q.remove();
                if(visited[curr] == false){
                    visited[curr] = true;
                    System.out.print(curr + " ");
                    for(int i=0 ;i< graph[curr].size();i++){
                        Edge e = graph[curr].get(i);
                        q.add(e.dest);
                    }
                }
            }
        }

        //DFS  ----- O(V+E) - the approach is to traverse the immediate neighbour of current node
        public static void dfs(ArrayList<Edge> graph[] , int current , boolean visited[]){
                System.out.print(current + " ");
                visited[current] = true;

                for(int i=0;i<graph[current].size();i++){
                    Edge e = graph[current].get(i);
                    if(visited[e.dest] == false) {
                        dfs(graph, e.dest, visited);
                    }
                }
        }

        //Modified DFS for finding all possible paths from source to destination ------  O(V^V)
        public static void StoDPaths(ArrayList<Edge> graph[] , int current , boolean visited[] ,String path , int target){
                if(current == target){
                    System.out.println(path + current);
                    return;
                }

                for(int i=0 ;i<graph[current].size();i++){
                    Edge e = graph[current].get(i);
                    if(visited[e.dest] == false){
                        visited[current] = true;
                        StoDPaths(graph , e.dest , visited,path+current,target );
                        visited[current] = false;
                    }
                }
        }

        //Cycle detection in Undirected graph
        public static boolean cycleinUndirectedGraph(ArrayList<Edge>[] graph, boolean[] visited, int current , int parent){
                  visited[current] =true;
                  for(int i=0;i<graph[current].size();i++){
                      Edge e = graph[current].get(i);

                      if(!visited[e.dest]){
                          if(cycleinUndirectedGraph(graph , visited , e.dest , current)){
                              return true;
                          }
                      }
                     else if(parent != e.dest){
                          return true;
                      }
                  }
            return false;
        }

    public static void main(String[] args) {
        int V = 7;

        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        boolean visited[] = new boolean[V];
//        for(int i=0;i<V;i++){
//            if(visited[i] == false){
//                bfs(graph , V , visited , i);
//            }
//        }
//            for(int i=0;i<V;i++){
//            if(visited[i] == false){
//                dfs(graph ,0,visited);
//            }
//        }
//        String path = "";
//        StoDPaths(graph ,0,visited ,path , 5 );
//
//        System.out.print(" ");

        System.out.print(cycleinUndirectedGraph(graph,visited ,0,-1));
    }
}
