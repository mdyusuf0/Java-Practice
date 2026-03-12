public class Max_Value_in_Array {
    public static void main(String[] args) {
        //aim is to find max value in a arrray
        //make an array
        //suppose first element as max
        //compare max to other elemnts in array
        //if upcoming elemnt is larger ,store it in a max vairable
        //print it at the end


        int[] arr = {34,65,76,34,92,39,19};
        int max = arr[0];
        for (int i = 0; i< arr.length;i++){
        if(arr[i]> max){
            max = arr[i];
             }
        }
         System.out.println("Max Value in Array is : "+ max);
    }
}
