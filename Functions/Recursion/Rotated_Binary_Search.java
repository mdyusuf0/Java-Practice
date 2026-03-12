import java.util.Scanner;

public class Rotated_Binary_Search {
    static int RBS(int[]arr,int target,int start,int end){
        if(start>end){
            return -1;
        }
        int mid = start+(end-start)/2;
        if(target==arr[mid]){
            return mid;
        }

        //condition to check if half arry is sorted
        if(arr[start]<arr[mid]){
            //so array is sortn then find if target exists
            if(target<=arr[mid] && target>=arr[start]){
                return RBS(arr,target,start,mid-1);
            }
            else
                return RBS(arr,target,mid+1,end);
        }
        //condition to check if target is on another half of array
        else{
            if(target>=arr[mid] && target<=arr[end]){
                return RBS(arr,target,mid+1,end);
            }
            else
                return RBS(arr,target,start,mid-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr ={5,6,7,8,9,1,2,3};
        int target = sc.nextInt();
        System.out.println(RBS(arr,target,0,arr.length-1));

    }
}
