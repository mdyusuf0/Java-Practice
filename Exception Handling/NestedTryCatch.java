public class NestedTryCatch {
    public static void main(String...v){
                 
        try{
            int arr[] = {8,9,4};
            

            try{
                 int a =5;
                 int b =0;
              int result = a/b;
             System.out.println(result);
            }
             catch (ArithmeticException e){
            System.out.println("Can not divide by zero");
           
          }        
          System.out.println(arr[5]);              
        }
        catch(ArrayIndexOutOfBoundsException e){
          System.out.println("Array out of Bound Exception");
        }
        finally{
            System.out.println("Program ended");
    }
}
}
