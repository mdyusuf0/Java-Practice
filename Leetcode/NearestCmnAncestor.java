import java.util.*;

class Node{
    int val;
    Node parent;
public Node(int val){
    this.val=val;
    this.parent=null;
    }
}
public class NearestCmnAncestor {
    public static void main(String[] args) {
        
    
    Scanner sc =new Scanner(System.in);
    int T = sc.nextInt(); // No of test cases
    for(int t =0;t<T;t++){
        //take inp nodes
        int N= sc.nextInt();
        int[] parentValues = new int[N];
        for(int i=0;i<N;i++){
            parentValues[i] = sc.nextInt();
        }
            Node[] nodes = new Node[N];
            for(int i =0;i<N;i++){
                nodes[i] = new Node(i); //creating araay of type nodes and assigin value i
            }
            for(int i=0;i<N;i++){
                if(parentValues[i]==-1){
                    nodes[i].parent= null;
                }
                else{
                    nodes[i].parent = nodes[parentValues[i]];
                }

            }   
            int x1= sc.nextInt();
            int x2 =sc.nextInt();
        
        Node ancestor = findnearestancestor(nodes[x1],nodes[x2]);
        if(ancestor==null){
            System.out.println("-1");
        }
        else{
            System.out.println(ancestor.val);
        }
       
    }
    sc.close();
     
}
public static Node findnearestancestor(Node node1,Node node2){
    Set<Node> set = new HashSet<>();
        while(node1!=null){
            set.add(node1);
            node1 = node1.parent;
        }
        while(node2!=null){
            if(set.contains(node2)){
                return node2;
            }
            node2= node2.parent;
    }
    return null;
    }
}