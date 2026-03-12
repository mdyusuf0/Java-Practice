//2341 answer will be by their position from back 4321 and answer is 2341.

import java.util.Scanner;

public class inversenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int inv = 0;
        int op = 1;
        while(n !=0){
            int od = n%10;
            int ip = od;
            int id = op;
           

            // make changes to inverse using ip and id
            inv = inv + id*(int)Math.pow(10,ip-1);
            n = n/10;
            op++;
        }
        System.out.println(inv);
        sc.close();
    }
    
}
