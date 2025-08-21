// print x^n (Stack height = logn)  


    class Printxpwrn{
	   
	   public static int Printnum(int x , int n){
		   
		   if (n==0){
			   return 1;			  
		   }
		   if (x==0){
			   return 0;
		   }
		    //if n is even
			if(n%2==0){
				return Printnum(x , n/2) * Printnum(x , n/2);
			}
			//if n is odd
			else{
				return Printnum(x , n/2) * Printnum(x , n/2) * x;
			}
	   }

    
   public static void main(String[]args){
   
    int x = 2; int n = 8;
	int output = Printnum(x , n);
	System.out.println(output);
	
   }
   }