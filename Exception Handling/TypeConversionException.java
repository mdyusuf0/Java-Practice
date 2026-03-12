class TypeConversionException {
     public static void main(String...a) {
        String s = "Yusuf";
        try{
           int num = Integer.parseInt(s);
           System.out.println(num);
        }
        catch (NumberFormatException e){
            System.out.println("Type Conversion Error");
        }
 }     
}
