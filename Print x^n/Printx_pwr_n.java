 class Printx_pwr_n{
	   
	    public static int Printnumx(int x , int n){
		   
		   if (n==0){
			   return 1;			  
		   }
		   if (x==0){
			   return 0;
		   }
		  int pwrx = Printnumx(x, n-1);
		   int pwrxn = x * pwrx;
		   return pwrxn;
	   }
  
   public static void main(String[]args){
   
    int x = 2; int n = 8;
	int output = Printnumx(x , n);
	System.out.println(output);
	
   }
   }