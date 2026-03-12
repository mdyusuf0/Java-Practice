import java.util.Scanner;

public class Know_Grades_by_Marks {
    //Write a program that will ask the user to enter his/her marks (out of 100).
    // Define a method that will display grades according to the marks entered as below:

    static String checkGrades(int marks){
        if(marks > 90 && marks <= 100){
            return "AA";
        }
        else if(marks > 80 && marks <= 90){
            return "AB";
        }
        else if(marks > 70 && marks <= 80){
            return "BB";
        }
        else if(marks > 60 && marks <= 70){
            return "BC";
        }
        else if(marks > 50 && marks <= 60){
            return "CC";
        }

        else if(marks > 40 && marks <= 50){
            return "CD";
        }
        else if(marks > 100){
            return "Enter a valid marks";


        }
         else
         { return "Fail";
         }


    }
    public static void main(String[] args) {
 Scanner sc=new Scanner(System.in);
 int n=sc.nextInt();
        String answer = checkGrades(n);
        System.out.println(answer);
    }
}

