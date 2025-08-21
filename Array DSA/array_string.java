import java.util.Arrays;
import java.util.Scanner;

public class array_string {
    public static void main(String[] args) {
        String[] str = new String[5];
        str[0] = "Yusuf";  //using index direclty
        

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i<str.length; i++){
        str[i] = sc.next();
        }
         str[0] = "Yusuf";
         System.out.println(Arrays.toString(str));
         sc.close();
    }
}
