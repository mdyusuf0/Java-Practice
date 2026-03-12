class Solution {
    public int[] buildArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        for(int i=0; i<n; i++){
        ans[i] = nums[nums[i]];
        }
        return ans;
        
    }
       public static void main(String...a){
       int[] nums = {0,2,1,5,3,4};
       Solution obj = new Solution();
       obj.buildArray(nums);
       
    }
}