import java.io.*;
class Writing{
public static void main(String...a){
try{
     FileOutputStream f1= new FileOutputStream("C:\\Users\\yusuf\\OneDrive\\Desktop\\java practical\\IO stream\\Write.txt");
	 
	 try{
		 
	String data = "This is File writing using FileOutputStream";
	d
	f1.write(data.getBytes());
	System.out.println("Successfully Wrote in File");
	 }
	 finally{
		 f1.close();
        } 
}
	 catch (IOException e){
		 System.out.println(e);
	 }
}
}
