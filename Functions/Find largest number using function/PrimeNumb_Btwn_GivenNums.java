//Define a method to find out if a number is prime or not.

import java.net.SocketOption;
import java.sql.SQLOutput;
import java.util.Scanner;

class PrimeNumb_Btwn_GivenNums{
    static Boolean isPrime(int m){
      boolean isPrime=true;
        if(m < 2) {
            return false;
        }
            for(int j = 2; j<=m/2;j++) {


                    if (m % j == 0) {
                        isPrime = false;
                        break;
                    }

        }
return isPrime;
    }
    static void printPrimes(int m, int n){
        for (int i = m; i <=n; i++) {

            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two number");
        int m = sc.nextInt();
        int n=sc.nextInt();
        printPrimes(m,n);

    }
}
