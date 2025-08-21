// tp print any string in reverse using recursion
//time complexity bid O(n)

  class PrintRev{
	    static int first = -1;
	     static  int  last = -1;
	  
	  public static void ReverseString(String str,int index, char element){
		 
		  if(index==str.length()){
			  System.out.println(first);
			  System.out.println(last);
			  return;
		  }
		  char charcurrent= str.charAt(index);
		  if (charcurrent==element){
		  if(first==-1){
			  first = index;
		  }
		  else{
			  last = index;
		  }
		  }
		  ReverseString(str,index+1,element);
	  }
	  public static void main(String...z){
		  String str= "bbadjakhhajkbajk";
              ReverseString(str,0,'a');     
     }
  }