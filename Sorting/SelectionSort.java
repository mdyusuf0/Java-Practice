class SelectionSort{

static void printarr(int[] arr){
   for(int i=0; i<arr.length;i++){
   System.out.print(arr[i]+ " ");
   }
}
public static void main(String...a){
    int[] arr= {3,7,4,8,1};
	
	
    for (int i=0;i<arr.length-1;i++){
		int smallest = i;
	for(int j=i+1; j<arr.length;j++){
	   if(arr[j]<arr[smallest]){
	   smallest= j;		
	   //swap
	   int temp = arr[i];
	   arr[i]= arr[smallest];
	   arr[smallest] = temp;
	    }
	  }
 	}
  SelectionSort sort = new SelectionSort();
  sort.printarr(arr);
    }
}