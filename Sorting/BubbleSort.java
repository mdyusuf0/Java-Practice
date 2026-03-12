class BubbleSort{

static void printarr(int[] arr){
   for(int i=0; i<arr.length;i++){
   System.out.print(arr[i]+ " ");
   }
}
public static void main(String...a){
    int[] arr= {3,7,4,8};
    for (int i=0;i<arr.length-1;i++){
	for(int j=1; j<arr.length-1-i;j++){
	   if(arr[j]>arr[j+1]){
	   //swap
	   int temp = arr[j];
	   arr[j]= arr[j+1];
	   arr[j+1] = temp;
	    }
	  }
 	}
  BubbleSort sort = new BubbleSort();
  sort.printarr(arr);
    }
}