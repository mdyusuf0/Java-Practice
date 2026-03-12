import java.util.Collections;
import java.util.ArrayList;

public class ArrayListPractice {
            public static void main(String...a){
                ArrayList<Integer> list = new ArrayList<Integer>();
				list.add(14);
				list.add(178);
				list.add(13);
				list.add(12);
				System.out.println(list);
				
                list.add(0, 10);

                list.set(2, 12);
                
                System.out.println(list);

                list.remove(2);
                System.out.println(list);
               Collections.sort(list);
               System.out.println(list);
            }
}
