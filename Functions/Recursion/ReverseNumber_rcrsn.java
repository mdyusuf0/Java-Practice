import java.sql.SQLOutput;

public class ReverseNumber_rcrsn {
    public static void main(String[] args) {

        reverse(46548);

        System.out.println(sum);

    }
    public static int reverse(int n){
        if(n%10==n){
            return n;
        }
        int rem=n%10;
        System.out.print(rem);
        return reverse(n/10);
        }


    static int sum = 0;
      static void reverse2(int n){
        if(n==0){
            return ;
        }
        int rem =n%10;
       sum = sum*10 + rem;
        reverse2(n/10);
    }
}
