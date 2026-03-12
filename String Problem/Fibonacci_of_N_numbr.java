import java.util.Scanner;

// if using recursion take,three variable a,b, n, Do sum of last two prev numbers....
// if using loop 
// https://javagoal.com/fibonacci-series-in-java/

class Fibonacci_of_N_numbr{
   
    public static void fibo(int a, int b,int n){
        if(n==0){
            return;
        }
        int c= a+b;
        System.out.println(c);
        fibo(b, c, n-1);
    }
    public static int fibo2(int n){
        if(n<2){
            return 1;
        }
        return fibo2(n-1)+fibo2(n-2);
    }
    // public static void main(String[] args) {
    //     int a=0;
    //     int b=1;
    //     int n=11;
    //   fibo(a, b, n);
    // }
    public static void main(String[] args) {
        // int n=6;
        // int a=0;
        // int b=1;
        // for(int i=0;i<n;i++){
        // int c =a+b;
        // System.out.println(c);
        //  a=b;
        //  b=c; 
        // }
        System.out.println(fibo2(7));

    }
}

