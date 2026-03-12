import java.util.Scanner;

class Myexception {
    public static void divide(){
       int a; int b;
        Scanner sc = new Scanner(System.in);
        
         System.out.println("Enter the first number");
         a= sc.nextInt();
         System.out.println("Enter the second number");
        b= sc.nextInt();
         
        try{
        int result = a/b;
        System.out.println( result);
    }
    
    catch (ArithmeticException e ){
       
        System.out.println("Can not divide by zero");
       
    }
    finally{
        System.out.println("Program Ended");
    }
       sc.close();
 
}

    public static void main(String...a){
    Myexception.divide(); 
    }
    
}