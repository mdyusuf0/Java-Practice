public class length_of_last_word {
    
   
    public static int lengthOfLastWord(String s) {
         
     int i =s.length()-1;
       
        while(i>=0 && s.charAt(i) == ' '){           
            i--;
        }

        int count =0;
        int j = i;
        while(j>=0 && s.charAt(j) !=' ' ){
        count++;
        j--;
        }
        return count;
    

    }
    public static void main(String[] args) {
        String s = "this is gapvfple    ";
       
        int count= lengthOfLastWord(s);
        System.out.println(count);
    }
    


}