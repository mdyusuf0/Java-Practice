// to check if array is sorted(strictly sorted)
//compare indx elmnt with indx+1 elemnt till str.length()

  class SortedArray{
	  public static boolean bool= true;
	   public static void CheckSorted(int arr[], int index){
		   if(index==arr.length-1){
			   return;
		   }
		   
		   if(arr[index]>=arr[index+1]){
			   bool = false;
			   return;
		   }	  
		  CheckSorted(arr,index+1);
	   }
	  
    public static void main(String...a)
      {
	  int arr[]  = {1,2,3,3,4,5};
	  CheckSorted(arr,0);
	  if (bool) {
            System.out.println("Sorted");
        } else {
            System.out.println("Not sorted");
        }
   }     
}