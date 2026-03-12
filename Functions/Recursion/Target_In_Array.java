public class Target_In_Array {
    public static void main(String[] args) {
 int [] arr = {1,45,2,6,79,25};
        System.out.println(findindex(arr,25,0));
        System.out.println(search(arr,25,0));
    }
    static  boolean search(int[] arr, int target,int index){
        if(index==arr.length){
            return false;
        }
        return (arr[index]==target || search(arr,target,index+1));  //get T/F || T/F

    }
    static  int findindex(int[] arr, int target,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }
        else  {
            return findindex(arr,target,index+1);
        }

    }
}
