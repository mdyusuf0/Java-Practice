public class SumofDigitsofAnyNumb_rcrsn {
    public static void main(String[] args) {
        System.out.println(digitsum(1254));
    }
    public static int digitsum(int n){
        if(n==0){
            return 0;
        }
        int rem=n%10;


        return rem+ digitsum(n/10);

    }
}
