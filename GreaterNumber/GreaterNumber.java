//using if-else condition
import java.util.Scanner;
class GreaterNumber{
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	       System.out.println("Enter First Number");
	int Num1 = sc.nextInt();
		   System.out.println("Enter Second Number");
	int Num2 = sc.nextInt();
	

    if(Num1> Num2){
        System.out.println("Num1 is Greater :)");
    }
    else{
        System.out.println("Num2 is Greater :)");
    }
     }
}