public class RemoveElement_Array {

    public static int removeElement(int[] nums, int val) {
        int slow = 0;
        for(int fast =0;fast<nums.length;fast++){
            if(nums[fast]!=val){
                nums[slow] = nums[fast];
                slow++;
            }
        }
        System.out.println(slow);
        return slow;
    }
     public static void main(String[] args) {
        int[] arr = {0,1,2,2,3,4,2,0};
        removeElement(arr, 2);


        
    }
}