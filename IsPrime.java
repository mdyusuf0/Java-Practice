import java.util.Scanner;
public class IsPrime {
    


    public static void main(String[] args) {
        
    

    Scanner sc = new Scanner(System.in);
     int n =sc.nextInt();
    for(int i=0;i<n;i++){
        int t= sc.nextInt();
       
    
    int count = 0;
         for(int j = 2; j*j <=t;j++){    
        if(t%j==0){
            count++;
            break;
        }
       
    }
    if(count==0){
        System.out.println("is Prime");
    }
    else
        System.out.println("Not Prime");
    }
    sc.close();

}

    
}
