package Graph;

import java.util.ArrayList;
import java.util.Stack;

public class KosaRaju {

    static class Edge{
        int src;
        int dest;

        Edge(int s , int d){
            this.src =s;
            this.dest =d;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0 ,2));
        graph[0].add(new Edge(0 ,3));

        graph[1].add(new Edge(1 ,0));

        graph[2].add(new Edge(2 ,1));

        graph[3].add(new Edge(3 ,4));
    }
    //Function to perform topological sort
    public static void topSort(ArrayList<Edge> graph[] , boolean visited[] ,int current , Stack<Integer> stk){
        visited[current] = true;

        for(int i=0 ;i<graph[current].size();i++){
            Edge e = graph[current].get(i);

            if(!visited[e.dest]){
             topSort(graph , visited ,e.dest , stk);
            }
        }
        stk.add(current);
    }

    public static void dfs(ArrayList<Edge> graph[] ,boolean visited[] , int current){
        visited[current] = true;
        System.out.print(current + " ");

        for(int i=0;i<graph[current].size();i++){
            Edge e= graph[current].get(i);

            if(!visited[e.dest]){
                dfs(graph,visited,e.dest);
            }
        }
    }

    public static void kosarajuAlgo(ArrayList<Edge> graph[] ,int V){


        //step1
        Stack<Integer> stk = new Stack<>();
        boolean visited[] = new boolean[V];

        for(int i=0;i<V;i++){
            if(!visited[i]){
                topSort(graph ,visited ,i ,stk);
            }
        }

        //step2
        ArrayList<Edge> trans[] = new ArrayList[V];
        for(int i=0;i<trans.length;i++){
            visited[i] = false;
            trans[i] = new ArrayList<>();
        }

        for(int i=0;i<V;i++){
            for(int j=0 ;j<graph[i].size();j++){
                Edge e = graph[i].get(j);
                trans[e.dest].add(new Edge(e.dest , e.src));
            }
        }

        //step 3
        while(!stk.isEmpty()){
            int curr = stk.pop();

            if(!visited[curr]){
                dfs(trans , visited , curr);
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        int V =5;
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        kosarajuAlgo(graph , V);
    }
}
