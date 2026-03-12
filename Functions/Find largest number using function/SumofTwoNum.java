import java.util.Scanner;

// Write a program to print the sum of two numbers entered by user by defining your own method.
 public class SumofTwoNum {
static int sum(int a,int b){
    int result = a+b;
    return result;
}
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
        System.out.println("enter the first number : ");
int a = input.nextInt();
System.out.println("enter the second number : ");
int b = input.nextInt();
int sum = sum(a,b);
System.out.println("Sum of Two Number : " + sum);

    }
}
