// tower of hanoi
//time complexity Big O(n^2)
  class TowerOfHanoi{
	  
	  public static void TOH(int n , String src, String hlpr , String dst){
		  //base case 1
		  if(n==1){
			  System.out.println(" Transfered " + n + " from " + src + " to " + dst);
			  return;
		  }
		  //transferring one disc from src to helper using dst as intermediate
		  TOH(n-1,src , dst , hlpr);
			    System.out.println("Transfered " + n + " from " + src + " to " + dst);
								
				
		  //transfering one disc from helper to destntion using src as intermediate
		  TOH(n-1 , hlpr , src , dst);
			  
	  }
      public static void main(String...a){
		  int n = 3;
		  TOH(n,"S","H","D");
		  
	  }
  } 