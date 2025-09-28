package Graph;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class TarjansAlgo {

    static class Edge{
        int src;
        int dest;

        Edge(int s, int d ){
            this.src = s;
            this.dest =d;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,2));
        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,3));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,2));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,1));

        graph[3].add(new Edge(3,0));
        graph[3].add(new Edge(3,4));
        graph[3].add(new Edge(3,5));

        graph[4].add(new Edge(4,3));
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,3));
        graph[5].add(new Edge(5,4));
    }

    public static void dfs(ArrayList<Edge> graph[] ,int current , boolean[] visited ,
                           int[] dt , int[] low , int time , int parent){

        visited[current] = true;
        dt[current] = low[current] = ++time;

        for(int i=0;i<graph[current].size();i++){
            Edge e = graph[current].get(i);

            if(e.dest == parent){
                continue;
            }else if(!visited[e.dest]){
                dfs(graph , e.dest , visited , dt,low,time ,current);
                low[current] = Math.min(low[e.dest] , low[current]);

                if(dt[current] < low[e.dest]){
                    System.out.print(current + "----------" + e.dest);
                }
            }else {
                low[current] = Math.min(low[current] ,dt[e.dest]);
            }
        }
    }

    public static void tarjans(ArrayList<Edge> graph[] ,int V ){
        boolean visited[] = new boolean[V];
        int dt[] = new int[V];
        int low[] = new int[V];
        int time =0;
        int parent =-1;

        for(int i=0;i<V;i++) {

        if(!visited[i]){
            dfs(graph , i ,visited ,dt,low,time,parent);
        }
        }
    }

    public static void tarjanDfs(ArrayList<Edge> graph[] , boolean visited[] , int current ,
                                 int dt[] , int low[] ,int parent ,int time ,boolean ap[]){

        visited[current] = true;
        dt[current] = low[current] = ++time;
        int children =0;

        for(int i=0;i<graph[current].size();i++){
            Edge e = graph[current].get(i);
            int neigh = e.dest;

            if(parent == neigh){
                continue;
            }
            else if(visited[neigh]){
                low[current] = Math.min(low[current] , dt[neigh]);
            }else if(!visited[neigh]){
                tarjanDfs(graph , visited , neigh , dt ,low ,current , time , ap);
                low[current] = Math.min(low[current] ,low[neigh]);

                if(dt[current] <= low[neigh] && parent != -1){
                   ap[current] = true;
                }
                children++;
            }
        }

        if(parent == -1 && children > 1){
            ap[current] = true;
        }


    }

    public static void getAP(ArrayList<Edge> graph[] , int V){
        int dt[] = new int[V];
        int low[] = new int[V];
        boolean visited[] = new boolean[V];
        boolean ap[] = new boolean[V];

        for(int i=0;i<V;i++){
            if(!visited[i]){
                tarjanDfs(graph ,visited ,i,dt ,low ,-1,0 ,ap);
            }
        }

        for(int i=0 ;i<V;i++){
            if(ap[i]){
                System.out.println("AP : " + i);
            }
        }
    }


    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        getAP(graph ,V);
    }
}
