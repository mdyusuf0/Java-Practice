import java.io.*;
class WriteDemo{
public static void main(String...a){
try{
     FileWriter f1= new FileWriter("C:\\Users\\yusuf\\OneDrive\\Desktop\\java practical\\IO stream\\Writing.txt");
	 
	 try{
		 
	f1.write("SuperMan is God");
}
      finally{
         f1.close();
}	 
System.out.println("File successfuly closed and data wrote");
          }
    
		 
	 catch (IOException e){
		 System.out.println("e");
	 }
}
}
