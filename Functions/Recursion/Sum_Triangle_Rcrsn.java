public class Sum_Triangle_Rcrsn {
    static void Sum_Triangle(int[] arr ){
        //base condition
        if(arr.length<=1){
            return ;
        }

        //new arr to store sum
        int[] newarr = new int[arr.length-1];

        //sum of elemnts and store into newarr
        for(int i =0 ;i<arr.length-1;i++) {
            newarr[i] = arr[i] + arr[i + 1];
        }

        //recursion call
            Sum_Triangle(newarr);
            printArray(arr);

    }
    static void printArray(int[] arr) {
        System.out.print("[ ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("]");
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6, 8};
    Sum_Triangle(arr);

    }
}
