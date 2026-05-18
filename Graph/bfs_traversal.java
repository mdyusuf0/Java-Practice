import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class bfs_traversal {
    static class Edge{
        int src;
        int dst;
        public Edge(int s,int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();    //empty arraylisit create on graph array
        } 
        //lets add edge values
        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,2));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,3));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,4));

        graph[3].add(new Edge(3,4));
        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,5));

        graph[4].add(new Edge(4,2));
        graph[4].add(new Edge(4,3));
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,4));
        graph[5].add(new Edge(5,3));
        graph[5].add(new Edge(5,6));

        graph[6].add(new Edge(6,5));

    }
    // public static void bfs(ArrayList<Edge> graph[],int start){
    //     Queue<Integer> q = new LinkedList<>();
    //     boolean[] visited = new boolean[graph.length];
    //     q.add(start);
    //     while(!q.isEmpty()){
    //         int curr = q.remove();
    //         if(!visited[curr]){     //check if curr visited or not
    //             System.out.print(curr+" ");  //print curr
    //             visited[curr] = true;     // mark curr true
    //             for(int i=0;i<graph[curr].size();i++){  //add neighbours node
    //                 Edge e = graph[curr].get(i);
    //                 q.add(e.dst);
    //             }
    //         }
    //     }
    // }
    public static void bfs(ArrayList<Edge> graph[],int start,boolean[] visited){
    Queue<Integer> q = new LinkedList<>();
    q.add(start);
    while(!q.isEmpty()){
        int curr = q.remove();
        if(!visited[curr]){
            System.out.print(curr + " ");
            visited[curr] = true;
            for(int i=0; i<graph[curr].size(); i++){
                Edge e = graph[curr].get(i);
                q.add(e.dst);
            }
        }
    }
}
    public static void main(String[] args) {
        int V = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        boolean[] visited= new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
              bfs(graph,0,visited);  //this works for disconnected graph too
        }  
        

    }
}
}