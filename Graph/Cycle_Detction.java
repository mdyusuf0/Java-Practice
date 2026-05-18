import java.util.ArrayList;
  
public class Cycle_Detction {
 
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
            graph[i] = new ArrayList<Edge>(); //empty arraylisit create on graph array
        } 
        graph[0].add(new Edge(0,1));
        graph[1].add(new Edge(1,2));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,1));     //cycle
        graph[3].add(new Edge(3,4));

    //     0 ---> 1 ---> 2
    //    ^      |
    //    |      v
    //    3 <----
    //    |
    //    v
    //    4
}

    

public static boolean isCyclic(ArrayList<Edge> graph[],boolean visited[],int curr,boolean recStack[]){
     visited[curr] = true;
     recStack[curr] = true;  // mark the current node in the recursion stack


    for(int i=0;i<graph[curr].size();i++){
        Edge e = graph[curr].get(i);
        if(recStack[e.dst]){
            return true;
        }
         else if(!visited[e.dst] && isCyclic(graph, visited, e.dst, recStack)){
        return true; 
    } 
    }
    recStack[curr]=false;
    return false;
}

    public static void main(String[] args) {
        int V = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        boolean visited[] = new boolean[graph.length];
        boolean recStack[]= new boolean[graph.length];
        for(int i =0;i<V;i++){
            if(!visited[i]){
                boolean iscycle = isCyclic(graph, visited, i, recStack);
                if(iscycle){
                    System.out.println(iscycle);
                }
            }
        }
        
       
       

    }

 }