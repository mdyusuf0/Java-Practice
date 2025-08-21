import java.util.*;

public class Array_2DInput {
    public static void main(String...args){
        int[][] arr =  new int[3][3];


        Scanner sc= new Scanner(System.in);


        for (int row= 0; row<arr.length ; row++){

            for (int col = 0; col < arr[row].length; col++){
                arr[row][col] = sc.nextInt();
            }
        }
        System.err.println(Arrays.deepToString(arr));
     sc.close();
    }
}
