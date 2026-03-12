import java.util.ArrayList;
import java.util.Scanner;

public class RepeatedTarget_Array {

      static ArrayList search(int[]arr,int target,int index, ArrayList<Integer> list){
          if(index==arr.length){
              return list;
          }
          if(arr[index]==target){
              list.add(index);
          }
          return search(arr,target,index+1,list);
      }

    static ArrayList search2(int[]arr,int target,int index){
          ArrayList<Integer> list = new ArrayList<>();  //creating array each time func is called
        if(index==arr.length){
            return list;
        }
        if(arr[index]==target){
            list.add(index);
        }
         ArrayList<Integer> ansFromBelowCalls =search2(arr,target,index+1); //adds value from below func calls to arraylist
        list.addAll(ansFromBelowCalls);  //adds all values to list and returns list
        return list;
    }

    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        System.out.println("Enter target number");
          int target = sc.nextInt();
          int[] arr = {2,7,6,4,5,1,2,6};


        System.out.println(search2(arr,target,0));  //calling search 2 function

    }
}
