import java.util.Scanner;

class Prime_Btwn_Two_Numbers{
    public static void main(String[] args) {
        
    

    Scanner sc = new Scanner(System.in);
     int start =sc.nextInt();
     int end = sc.nextInt();
   for(int i =start+1; i<= end;i++){   
    
    int count = 0;
         for(int j = 2; j*j <=i;j++){    
        if(i%j==0){
            count++;    
        }
       
    }
    if(count==0){
        System.out.println(i);
    }
        
    }

}
}