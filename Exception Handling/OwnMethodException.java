public class OwnMethodException {
  
    
    // Method that may throw NumberFormatException
    public static int readNumber(String s) {
        return Integer.parseInt(s);  // risky conversion
    }

    public static void main(String[] args) {
        try {
            int num = readNumber("Yusuf"); // invalid number
            System.out.println(num);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
    }
}


