public class ArrayOutofBoundException {
    public static void main(String...a){
        try{
        int arr[] = {1,3,2};
        System.out.println(arr[6]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array is out of bound");
        }
    }
}
