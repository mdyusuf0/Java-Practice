import java.util.Scanner;

class java_array{
    public static void main(String []args){
        int[] arr = new int[6];
        arr [4]= 45;
         System.out.println(arr[4]);
        Scanner sc = new Scanner(System.in);
       
         //array using for loop with input  
         for (int i= 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
            System.out.println(arr[i] + " ");
         }


         //using enhanced for loop
          for (int nums : arr) //for every elemt in arr , print the array
          {
            System.err.println(nums);
          }
         sc.close();
    }
}