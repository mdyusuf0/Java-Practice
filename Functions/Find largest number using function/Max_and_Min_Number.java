import java.util.Scanner;

class MaxandMinNumber{
    static int max(int num1,int num2,int num3){


        if(num1>num2 && num1>num3){
            return num1;

        }
        else if(num2>num1 && num2>num3){
            return num2;
        }
        else if(num3>num1 && num3>num2){
            return num3;

        }
        else{
           return num1;
        }

    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter three number: ");
    int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    int num3 = sc.nextInt();
    int result = max(num1,num2,num3);
    System.out.println(result);



}
}