//Write a function to check if a given triplet is a Pythagorean triplet or not.
// (A Pythagorean triplet iswhen the sum of the square of two numbers is equal to
// the square of the third number).
public class CheckPythagorean {
    static Boolean isPythagorean(int a,int b,int c) {
       int a_sqr = a*a;
       int b_sqr = b*b;
       int c_sqr = c*c;
       if(c_sqr == a_sqr+b_sqr){
           return true;
       }
        else if(b_sqr == a_sqr+c_sqr){
            return true;
        }
       else if(a_sqr == b_sqr+c_sqr){
            return true;
        }
       return false;
    }



    public static void main(String[] args) {
          Boolean result=  isPythagorean(5,12,13);
          System.out.println(result);
    }
}
