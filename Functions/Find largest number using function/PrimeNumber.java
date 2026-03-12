//Define a method to find out if a number is prime or not.

import java.util.Scanner;

public class PrimeNumber {
    static Boolean isPrime(int n){
         for (int i = 2; i < n-1; i++) {
             if (n%i==0){
                return false;
             }
         }
     return true;
        }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
      Boolean answer=  isPrime(n);
        System.out.println(answer);
    }
}
