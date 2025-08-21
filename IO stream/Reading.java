import java.io.*;
class Reading{

public static void main(String...a){
   try{
         FileReader f1 = new FileReader("C:\\Users\\yusuf\\OneDrive\\Desktop\\java practical\\IO stream\\Reading.txt");
        try{
			int i;
	 	  while((i=f1.read())!=-1){
			  System.out.print((char)i);
		  }			
		} 
		finally{
			f1.close();
		}
		}
		catch(IOException e){
			System.out.println(e);
		
     }
   }
}