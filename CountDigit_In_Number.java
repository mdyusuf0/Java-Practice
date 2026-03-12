public class CountDigit_In_Number {
    public static int count_digit(int n){
        n = Math.abs(n); //handles negative number
    if(n<10){
        return 1;
    }
    
    
    return 1+ count_digit(n/10);
        
    }
    public static void main(String[] args) {
        int n = -123634;
        
        System.out.println(count_digit(n));
    }
}
