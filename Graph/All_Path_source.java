import java.util.ArrayList;
public class All_Path_source {
    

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
public static void printAllPath(ArrayList<Edge> graph[],boolean visited[],int curr,String path,int tar){
   
    if(curr==tar){
        System.out.println(path);
        return;
    }
    
    for(int i=0;i<graph[curr].size();i++){
        Edge e = graph[curr].get(i);
         if(!visited[e.dst]){
        visited[curr] = true;   //first mark is visited so that it wont go in loop
        printAllPath(graph, visited, e.dst,path+e.dst,tar);  //find next node
        visited[curr] = false;  //unvisit the curr node,,,backtracking
    }
    }
}
    public static void main(String[] args) {
        int V = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[V];
        createGraph(graph);
        boolean visited[] = new boolean[graph.length];  
        
      printAllPath(graph, visited, 0,"0",5);

    }
}


