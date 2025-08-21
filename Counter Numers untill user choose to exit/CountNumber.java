/*Write a program to enter the numbers till the user wants and at the end it
 should display the count of positive, negative and zeros entered. */


import java.util.Scanner;

class CountNumber{

public static void main(String...a){
Scanner sc = new Scanner(System.in);
int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;
int count =1;
String choice = "yes";
do{
	System.out.println("Enter a Number");
	int n = sc.nextInt();
	  if (n > 0) {
                positiveCount++;
            } else if (n < 0) {
                negativeCount++;
            } else {
                zeroCount++;
            }
	
	System.out.println(count);
	count++;
	System.out.println("Do you want to continue: Yes/No");
	choice = sc.next();
   }
    while(choice.equalsIgnoreCase("Yes"));
	System.out.println("Positive numbers: " + positiveCount);
        System.out.println("Negative numbers: " + negativeCount);
        System.out.println("Zero numbers: " + zeroCount);
	
	
}
}