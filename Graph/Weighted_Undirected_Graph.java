import java.util.*;
public class Weighted_Undirected_Graph {
    
    static class Edge{
        int src,dst,weight;
        public Edge(int s,int d,int w){
            this.src=s;
            this.dst=d;
            this.weight=w;
        }
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();    //empty arraylisit create on graph array
        } 
        //lets add edge values
        graph[0].add(new Edge(0,1,2));

        graph[1].add(new Edge(1,2,10));
        graph[1].add(new Edge(1,0,2));
        graph[1].add(new Edge(1,3,-1));

        graph[2].add(new Edge(2,3,0));
        graph[2].add(new Edge(2,1,10));

        graph[3].add(new Edge(3,2,0));
        graph[3].add(new Edge(3,1,-1));

    }
    public static void main(String[] args) {
        int V = 4;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        //print 2's neighbrs
        for(int i=0;i<graph[1].size();i++){
            Edge e = graph[1].get(i);
            System.out.print(e.dst+","+e.weight+" "); //print destination ,edge
        }
        
    }
}


