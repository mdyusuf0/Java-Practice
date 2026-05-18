import java.util.Scanner;

public class Climbing_Stairs {

     public static int fib(int n){
        if(n<=2){
            return n;
        }
        int prev =1;
        int next = 2;
        for(int i =3;i<=n;i++){
            int curr = prev+next;
            prev = next;
            next =curr;
        }
        return next;
     }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fib(n));
        sc.close();
    }
    
}
