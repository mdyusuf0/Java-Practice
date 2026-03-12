public class CountZero_rcrsn {
     public static int countZero(int n,int count) {
         if (n % 10 == n) {
             return count;
         }
         if (n % 10 == 0) {
             return countZero(n / 10, count + 1);
         } else {
             return countZero(n / 10, count);
         }

     }

      static int countZero2(int n){

         int count;
         return helper(n,0);
     }
     public static int helper(int n,int count){
         if(n==0){
             return count;
         }
         if(n%10==0){
             return helper(n/10,count+1);
         }
         else{
             return helper(n/10,count);
         }
     }
     public static void main(String[] args) {
        int n=502304002;
         System.out.println(countZero2(n));
    }
}
