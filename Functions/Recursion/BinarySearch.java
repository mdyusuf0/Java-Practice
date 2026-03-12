public class BinarySearch {
    public static void main(String[] args) {
        int[] arr ={22,45,98,165,221,314};
        int target= 98;
        System.out.println(search(arr,target,0,arr.length-1));
    }
    static int search(int[] arr , int target, int s ,int e){
        if(s>e){
            return -1;
        }
        int mid = (s - (s-e))/2;

        if(arr[mid]==target){
            return mid;
        }
        else if(arr[mid]>target){
            return search (arr,target, s,mid);
        }
        else{
            return search (arr,target,s,mid+1);
        }
    }
}
