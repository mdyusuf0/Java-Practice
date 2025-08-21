class BubbleSort{
	
	public static void printarray(int[] array){
		for(int i=0;i<array.length;i++){
			System.out.print(array[i]+ " ");
	}
		System.out.println();
	}
public static void main(String...args)
{
int[] array = {5,8,3,1,9,2};
for(int i=0; i<array.length-1;i++)
{
	for(int j =0; j <array.length-i-1;j++){
		//swap
		if(array[j]>array[j+1])
		{
		int tmp = array[j];
		array[j]=array[j+1];
		array[j+1]=tmp;
		
		}
	
	}
}
System.out.println("Sorted Array");
printarray(array);


}
}