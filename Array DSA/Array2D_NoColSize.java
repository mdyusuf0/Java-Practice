
public class Array2D_NoColSize {
    public static void main(String...args){
        int[] [] arr= {
            {1,5,3},{2,8},{1,8,3,9}
        };
        
        

        for (int row= 0; row<arr.length ; row++){

            for (int col = 0; col < arr[row].length; col++){
                System.out.print(arr[row][col] + " ");
            }
            System.err.println();
        }
        
    }
}
