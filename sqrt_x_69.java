class sqrt_x_69{
    public static double mysqrt(int x){
    //use binary search to find sqrt of x
    int start=1,end=x/2,ans=0;

    if(x<=1){
        return x;
    }
    while(start<=end){
        int mid = start + (end-start)/2;
        if((long)mid*mid==x){
            return mid;
        }
        if((long)mid*mid<=x){
             ans=mid;
            start= mid+1;
        }    
        else{
            end= mid-1;
        }
    }
    return ans;
    

         
    }
    public static void main(String[] args) {
        
       System.out.println( mysqrt(6));
        
    }
}