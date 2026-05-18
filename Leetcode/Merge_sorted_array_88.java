class Merge_sorted_array_88{
    public void merge(int[] nums1, int m, int[] nums2, int n) {

    
    int i=m-1,j=n-1;
     int k=m+n-1;
     
     while(j>=0){
       
        if(i>=0 && nums1[i]>=nums2[j]){
            nums1[k] = nums1[i];
            i--;
            k--;
        }
        else{
            nums1[k] = nums2[j];
            k--;
            j--;
        }
    
    for(int num : nums1){
        System.out.println(num);
    }
}
}
        
    public static void main(String[] args) {
        Merge_sorted_array_88 obj = new Merge_sorted_array_88();
        int[] nums1 = {0};
         int m = 0;
          int[] nums2 = {1};
           int n = 1;
        obj.merge(nums1, m, nums2, n);
        
    }
}