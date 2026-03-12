//given a number
//find the remainder of it
//print the remainder with nextline
//pass the remianig number to recrns functn

public class Digit_of_Numb {
   
    public static int print_digit(int n){
        int rem=0;
    if(n==0){
        return 0;
    }
    System.out.println(rem);
    return rem*10 + print_digit(n%10);

     
    

    }
    public static void main(String[] args) {
        System.err.println(print_digit(5642));
    }
}

