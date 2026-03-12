public class Search_insert_postion {

    
    public static int searchInsert(int[] nums, int target) {
    return  search(nums,0,nums.length,target);
        
    }
    public static int search(int[] nums,int start,int end,int target){
        int mid = (start+end)/2;
        if(target == nums[mid]){
            return mid;
        }
        if(target<nums[mid]){
            search(nums,start,mid-1,target);
        }
        else{
        search(nums,mid+1,end,target);
        }
    return target;
    
    }

    public static void main(String[] args) {
        int[] nums = {1,3,5,6};
        int target = 2;
        searchInsert(nums, target);
        
    }
}