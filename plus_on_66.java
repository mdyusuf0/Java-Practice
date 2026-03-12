class plus_one_66{
     public static int[] plusOne(int[] digits) {
       
    int i = digits.length-1;     
        while(i>=0 && digits[i]==9){
            digits[i]=0;
            i--;
        }
        
    
    if(i>=0){
        digits[i] +=1;
        return digits;
    }
    else{
        int[] newarr = new int[digits.length+1];      
        newarr[0] = 1;
        return newarr;
        
    }
    
}
    public static void main(String[] args) {
        int[] arr= {1,4,5};
        plusOne(arr);
        for (int nums: arr){
         System.out.println(nums);
        }
        
    }
}