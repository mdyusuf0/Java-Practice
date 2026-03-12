class multiplecatchblocks{
    public static void main(String[] args) {
         
          int a =5;
            int b =0;
        try{  
            
            int result = a/b;
             System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println("Can not divide by zero");
           
        }
        try{
            int arr[] = {1,5,6};
            System.out.println(arr[6]);
        }
            
        
      
        catch(ArrayIndexOutOfBoundsException e){
          System.out.println("Array out of Bound Exception");
        }
        
        catch(Exception e ){
            System.out.println("Other Exception");
        }        
    }
}