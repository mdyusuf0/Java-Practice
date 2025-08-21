import java.util.ArrayList;
import java.util.Scanner;

class ArrayList1D{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(3);


        Scanner in = new Scanner(System.in);

        //adding values to arraylist
        list.add(54);
        list.add(34);
        list.add(769);
        list.add(424);
        list.add(21);
        list.add(42);
        System.out.println(list);


    //taking input using for loop
    //  for(int i=0;i<4 ;i++){
    //     list.add(in.nextInt());
    //  }


    //taking input as while loop bcoz it can take input as much as we want
    while(true){
        int num = in.nextInt();
        if(num == -1)
        break;
        list.add(num);

    }
    System.err.println("ArrayList: "+ list);
     in.close();
        
    }

}