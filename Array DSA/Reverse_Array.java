import java.util.Arrays;
public class Reverse_Array {
    public static void main(String[] args) {
        int[] arr = {1,4,6,34,67,23,78,22};
        reverse(arr);
           System.out.println(Arrays.toString(arr));
          }
          

          //this reverse function calls swap function while iterating though array
         static void reverse(int[] arr ){   
            int start = 0;
                int end = arr.length-1;
            for (int i = start; i<end;i++){
                 
                 while(start<end){     //conditon
                 swap(arr , start, end);  ///calling swap function 
                start++;
                end--;
             }
        }
    }

    //swaps the values of given any two indexes
          static void swap(int[] arr , int index1 , int index2){
            int temp = arr[index1];
            arr[index1]= arr[index2];
            arr[index2] = temp;
              }
}
