
//wap to calculate prcntge of student,given 5 marks subjects.
import java.util.Scanner;

public class PercentageCalc {
    public static void main(String...a){
        Scanner sc = new Scanner(System.in);
    System.out.println("Enter No. of Subjects Respectiviely: ");
     int subjects= sc.nextInt();
     int totalmarks = 0;
     for(int i =0; i<subjects;i++ ){
        int n = sc.nextInt();
         totalmarks = totalmarks + n;
        
        
        }
        double totalvalue = subjects*100;
        double percentage = (totalmarks/totalvalue)*100;
        System.out.println(percentage);
        sc.close();
        
     }
   

    }
    

