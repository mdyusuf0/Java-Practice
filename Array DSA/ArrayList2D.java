import java.util.Scanner;
import java.util.ArrayList;
public class ArrayList2D {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>(5);
        Scanner sc = new Scanner(System.in);


        //intialization  
        for(int i=0; i<3 ; i++){
            list.add(new ArrayList<>());   //create  3 rows
        }
        //taking input using for loop 
        for(int i=0; i<3 ; i++){
           for(int j=0; j<3; j++){
               list.get(i).add(sc.nextInt());       
           } 
        }
        //multi dim can also be printed direclty like this
          System.out.println(list);
          sc.close(); 
    }
    
}
