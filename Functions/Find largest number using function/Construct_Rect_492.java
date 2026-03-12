import java.util.Arrays;
import java.util.Scanner;

class Construct_Rect_492 {
    public int[] constructRectangle(int area) {

        int W =  (int)Math.sqrt(area);
        int L =0;
        while(W>=1){
            if(area%W==0){
                 L = area/W;
                 break;
            }
            else{
            W--;
            }
        }
        return new int[]{L,W};
        }

    public static void main(String[] args) {

        Construct_Rect_492 s = new Construct_Rect_492();
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] result =s.constructRectangle(n);
        System.out.println(Arrays.toString(result));

    }
    }