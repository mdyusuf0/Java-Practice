// number 5489
//count 1 then divide the number with 10 while loop is not 0;

public class CountDigit_inNumbr {
    public static void main(String[] args) {
        int count =0;
        int num =465658000;
        while( num!=0){
            count ++;
            num = num/10;
        }
        System.out.println(count);
    }
    
}
