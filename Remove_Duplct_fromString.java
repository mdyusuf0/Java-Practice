public class Remove_Duplct_fromString {
    
    public static int removeDuplicates(int[] nums) {


        int slow=0;
        int fast=1;
       while(fast<nums.length){
        if(nums[slow]==nums[fast]){
            fast++;
        }
        else{
            slow++;
            nums[slow]=nums[fast];
            fast++;
        }
       }
       int k = slow+1;
        System.out.println(k);
       return k;
        
    }
    public static void main(String[] args) {
        int [] newarr = {0,0,1,1,2,2,3,4};
        removeDuplicates(newarr);
       
        
    }
}

