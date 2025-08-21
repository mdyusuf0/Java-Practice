
import java.io.*;
public class W7 {
public static void main(String[] args) {
try {
PrintWriter writer = new PrintWriter(System.out);
String s = String.format("Yusuf %c",(char)9 + 97);
writer.write(s);

writer.close();
} catch (Exception e) {
System.out.println(e);
}
}
}
	